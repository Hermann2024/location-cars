package com.locauto.catalog.config;

import com.locauto.catalog.entity.VehicleEntity;
import com.locauto.catalog.repository.VehicleRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;
import java.util.List;

@Configuration
public class CatalogDataInitializer {

    @Bean
    CommandLineRunner seedCatalog(VehicleRepository vehicleRepository) {
        return args -> {
            if (vehicleRepository.count() > 0) {
                return;
            }

            vehicleRepository.saveAll(List.of(
                    new VehicleEntity(null, "TES-M3", "Tesla Model 3", "Electrique", "Autonomie 513 km", "Paris", new BigDecimal("89"), 4.9, true, "https://images.unsplash.com/photo-1560958089-b8a1929cea89?auto=format&fit=crop&w=1200&q=80", "Autopilot|Charge rapide|Berline premium"),
                    new VehicleEntity(null, "REN-M5", "Renault Megane E-Tech", "Electrique", "Compacte urbaine", "Lyon", new BigDecimal("64"), 4.7, true, "https://images.unsplash.com/photo-1550355291-b8a1929cea89?auto=format&fit=crop&w=1200&q=80", "Camera 360|Apple CarPlay|Confort ville"),
                    new VehicleEntity(null, "BMW-IX1", "BMW iX1", "SUV", "SUV premium familial", "Marseille", new BigDecimal("112"), 4.8, false, "https://images.unsplash.com/photo-1492144534655-ae79c964c9d7?auto=format&fit=crop&w=1200&q=80", "Toit panoramique|GPS live|Coffre XL"),
                    new VehicleEntity(null, "FIA-500E", "Fiat 500e", "Citadine", "Parfaite pour les centres-villes", "Bordeaux", new BigDecimal("49"), 4.6, false, "https://images.unsplash.com/photo-1549399542-7e3f8b79c341?auto=format&fit=crop&w=1200&q=80", "Format mini|Consommation basse|Stationnement facile"),
                    new VehicleEntity(null, "HYU-ION5", "Hyundai Ioniq 5", "Electrique", "Design neo-retro", "Nice", new BigDecimal("95"), 4.9, true, "https://images.unsplash.com/photo-1503376780353-7e6692767b70?auto=format&fit=crop&w=1200&q=80", "V2L|Sieges relax|Recharge ultra rapide"),
                    new VehicleEntity(null, "PEU-E208", "Peugeot e-208", "Citadine", "Dynamique et connectee", "Toulouse", new BigDecimal("58"), 4.5, true, "https://images.unsplash.com/photo-1511919884226-fd3cad34687c?auto=format&fit=crop&w=1200&q=80", "Cockpit 3D|Bluetooth|Faible budget")
            ));
        };
    }
}
