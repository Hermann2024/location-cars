import { useEffect, useState } from "react";

const apiUrl = "/api/app";

const loginDefaults = { email: "lea@locauto.fr", password: "demo123" };
const today = new Date();
const tomorrow = new Date(today);
tomorrow.setDate(today.getDate() + 1);
const dayAfterTomorrow = new Date(today);
dayAfterTomorrow.setDate(today.getDate() + 2);

function toDateInputValue(date) {
  return date.toISOString().slice(0, 10);
}

export default function App() {
  const [home, setHome] = useState(null);
  const [vehicles, setVehicles] = useState([]);
  const [filters, setFilters] = useState({ city: "", category: "" });
  const [session, setSession] = useState(null);
  const [bookings, setBookings] = useState([]);
  const [loginForm, setLoginForm] = useState(loginDefaults);
  const [selectedVehicle, setSelectedVehicle] = useState("");
  const [bookingForm, setBookingForm] = useState({
    customerEmail: loginDefaults.email,
    vehicleCode: "",
    startDate: toDateInputValue(tomorrow),
    endDate: toDateInputValue(dayAfterTomorrow)
  });
  const [status, setStatus] = useState("");
  const [token, setToken] = useState("");
  const [loginLoading, setLoginLoading] = useState(false);
  const [bookingLoading, setBookingLoading] = useState(false);

  useEffect(() => {
    Promise.all([
      fetch(`${apiUrl}/home`).then((res) => res.json()),
      fetch(`${apiUrl}/vehicles`).then((res) => res.json())
    ]).then(([homeData, vehiclesData]) => {
      setHome(homeData);
      setVehicles(vehiclesData);
      if (vehiclesData.length) {
        setSelectedVehicle(vehiclesData[0].code);
        setBookingForm((current) => ({ ...current, vehicleCode: vehiclesData[0].code }));
      }
    });
  }, []);

  const cities = home?.highlights?.cities ?? [];
  const categories = home?.highlights?.categories ?? [];

  const visibleVehicles = vehicles.filter((vehicle) => {
    const cityMatch = !filters.city || vehicle.city === filters.city;
    const categoryMatch = !filters.category || vehicle.category === filters.category;
    return cityMatch && categoryMatch;
  });

  const currentVehicle = visibleVehicles.find((vehicle) => vehicle.code === selectedVehicle) || visibleVehicles[0];

  async function handleLogin(event) {
    event.preventDefault();
    setLoginLoading(true);
    setStatus("");

    try {
      const response = await fetch(`${apiUrl}/auth/login`, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(loginForm)
      });

      if (!response.ok) {
        throw new Error("Connexion impossible. Verifiez votre email et votre mot de passe.");
      }

      const data = await response.json();
      setSession(data);
      setToken(data.token);
      setBookingForm((current) => ({ ...current, customerEmail: data.user.email }));

      const bookingResponse = await fetch(`${apiUrl}/bookings?email=${encodeURIComponent(data.user.email)}`, {
        headers: { Authorization: `Bearer ${data.token}` }
      });

      if (!bookingResponse.ok) {
        throw new Error("Connexion reussie, mais les reservations n'ont pas pu etre chargees.");
      }

      setBookings(await bookingResponse.json());
      setStatus(data.message);
    } catch (error) {
      setSession(null);
      setToken("");
      setBookings([]);
      setStatus(error.message);
    } finally {
      setLoginLoading(false);
    }
  }

  async function handleBooking(event) {
    event.preventDefault();
    setBookingLoading(true);
    setStatus("");

    const payload = {
      customerEmail: bookingForm.customerEmail,
      vehicleCode: bookingForm.vehicleCode,
      startDate: bookingForm.startDate,
      endDate: bookingForm.endDate
    };

    try {
      if (!token) {
        throw new Error("Connectez-vous avant de confirmer une reservation.");
      }

      const response = await fetch(`${apiUrl}/bookings`, {
        method: "POST",
        headers: {
          "Content-Type": "application/json",
          Authorization: `Bearer ${token}`
        },
        body: JSON.stringify(payload)
      });

      if (!response.ok) {
        const errorText = await response.text();
        throw new Error(errorText.includes("400")
          ? "La reservation est invalide. Verifiez les dates choisies."
          : "La reservation n'a pas pu etre creee.");
      }

      const data = await response.json();
      setBookings((current) => [data, ...current]);
      setStatus(`Reservation ${data.bookingId} confirmee pour ${data.vehicleName}.`);
    } catch (error) {
      setStatus(error.message);
    } finally {
      setBookingLoading(false);
    }
  }

  return (
    <div className="page-shell">
      <header className="hero">
        <nav className="topbar">
          <div className="brand-wrap">
            <div className="brand-kicker">Depuis Hermann</div>
            <div className="brand">Hermann Loc-Auto</div>
          </div>
          <div className="nav-copy">Location premium, electrique et executive</div>
        </nav>

        <div className="hero-grid">
          <section className="hero-copy">
            <p className="eyebrow">Hermann Loc-Auto</p>
            <h1>La location auto haut de gamme, pensee pour une clientele moderne.</h1>
            <p className="lede">
              {home?.headline || "Reservez une flotte electrique et premium avec une experience claire, rapide et elegante."}
            </p>

            <div className="stat-grid">
              {home?.stats?.map((stat) => (
                <article key={stat.label} className="stat-card">
                  <strong>{stat.value}</strong>
                  <span>{stat.label}</span>
                </article>
              ))}
            </div>
          </section>

          <aside className="glass-panel">
            <h2>Espace client Hermann</h2>
            <p>Connectez-vous avec votre compte pour acceder a vos reservations et finaliser votre dossier.</p>
            <form onSubmit={handleLogin} className="stack-form">
              <input
                type="email"
                placeholder="Email"
                value={loginForm.email}
                onChange={(event) => setLoginForm((current) => ({ ...current, email: event.target.value }))}
              />
              <input
                type="password"
                placeholder="Mot de passe"
                value={loginForm.password}
                onChange={(event) => setLoginForm((current) => ({ ...current, password: event.target.value }))}
              />
              <button type="submit" disabled={loginLoading}>
                {loginLoading ? "Connexion..." : "Ouvrir mon espace"}
              </button>
            </form>
            <p className="status-line">Acces demo: lea@locauto.fr / demo123</p>
            <p className="status-line">{status}</p>
            {session && (
              <div className="user-chip">
                <img src={session.user.avatar} alt={session.user.fullName} />
                <div>
                  <strong>{session.user.fullName}</strong>
                  <span>{session.user.city} / {session.user.plan}</span>
                </div>
              </div>
            )}
          </aside>
        </div>
      </header>

      <main className="content">
        <section className="section-head">
          <div>
            <p className="eyebrow">Collection</p>
            <h2>Une selection de vehicules disponible dans plusieurs villes</h2>
          </div>
          <div className="filters">
            <select value={filters.city} onChange={(event) => setFilters((current) => ({ ...current, city: event.target.value }))}>
              <option value="">Toutes les villes</option>
              {cities.map((city) => <option key={city} value={city}>{city}</option>)}
            </select>
            <select value={filters.category} onChange={(event) => setFilters((current) => ({ ...current, category: event.target.value }))}>
              <option value="">Toutes les categories</option>
              {categories.map((category) => <option key={category} value={category}>{category}</option>)}
            </select>
          </div>
        </section>

        <section className="fleet-layout">
          <div className="fleet-grid">
            {visibleVehicles.map((vehicle) => (
              <article
                key={vehicle.code}
                className={`vehicle-card ${selectedVehicle === vehicle.code ? "selected" : ""}`}
                onClick={() => {
                  setSelectedVehicle(vehicle.code);
                  setBookingForm((current) => ({ ...current, vehicleCode: vehicle.code }));
                }}
              >
                <img src={vehicle.image} alt={vehicle.name} />
                <div className="vehicle-card-body">
                  <div className="vehicle-topline">
                    <span>{vehicle.category}</span>
                    <span>{vehicle.city}</span>
                  </div>
                  <h3>{vehicle.name}</h3>
                  <p>{vehicle.tagline}</p>
                  <div className="vehicle-meta">
                    <strong>{vehicle.pricePerDay} EUR / jour</strong>
                    <span>{vehicle.rating} / 5</span>
                  </div>
                </div>
              </article>
            ))}
          </div>

          {currentVehicle && (
            <aside className="booking-panel">
              <img src={currentVehicle.image} alt={currentVehicle.name} className="booking-cover" />
              <div className="booking-copy">
                <p className="eyebrow">Reservation privee</p>
                <h3>{currentVehicle.name}</h3>
                <p>{currentVehicle.features.join(" / ")}</p>
              </div>

              <form onSubmit={handleBooking} className="stack-form">
                <input
                  type="email"
                  placeholder="Email client"
                  value={bookingForm.customerEmail}
                  onChange={(event) => setBookingForm((current) => ({ ...current, customerEmail: event.target.value }))}
                />
                <input
                  type="date"
                  value={bookingForm.startDate}
                  onChange={(event) => setBookingForm((current) => ({ ...current, startDate: event.target.value }))}
                  min={toDateInputValue(today)}
                  required
                />
                <input
                  type="date"
                  value={bookingForm.endDate}
                  onChange={(event) => setBookingForm((current) => ({ ...current, endDate: event.target.value }))}
                  min={bookingForm.startDate || toDateInputValue(dayAfterTomorrow)}
                  required
                />
                <button type="submit" disabled={bookingLoading}>
                  {bookingLoading ? "Confirmation..." : "Confirmer la reservation"}
                </button>
              </form>
            </aside>
          )}
        </section>

        <section className="dashboard">
          <div className="section-head">
            <div>
              <p className="eyebrow">Compte client</p>
              <h2>Reservations recentes</h2>
            </div>
            <span className="pill">{session ? session.user.email : "Connectez-vous"}</span>
          </div>

          <div className="booking-list">
            {bookings.length === 0 && <p>Aucune reservation chargee.</p>}
            {bookings.map((booking) => (
              <article key={booking.bookingId} className="booking-item">
                <div>
                  <strong>{booking.vehicleName}</strong>
                  <span>{booking.startDate} au {booking.endDate}</span>
                </div>
                <div>
                  <strong>{booking.totalPrice} EUR</strong>
                  <span>{booking.status}</span>
                </div>
              </article>
            ))}
          </div>
        </section>
      </main>
    </div>
  );
}
