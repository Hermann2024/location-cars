package com.locauto.auth.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "users")
public class UserEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String fullName;

    @Column(nullable = false)
    private String city;

    @Column(nullable = false)
    private String plan;

    @Column(nullable = false, length = 1000)
    private String avatar;

    @Column(nullable = false)
    private String passwordHash;

    public UserEntity() {
    }

    public UserEntity(Long id, String email, String fullName, String city, String plan, String avatar, String passwordHash) {
        this.id = id;
        this.email = email;
        this.fullName = fullName;
        this.city = city;
        this.plan = plan;
        this.avatar = avatar;
        this.passwordHash = passwordHash;
    }

    public Long getId() {
        return id;
    }

    public String getEmail() {
        return email;
    }

    public String getFullName() {
        return fullName;
    }

    public String getCity() {
        return city;
    }

    public String getPlan() {
        return plan;
    }

    public String getAvatar() {
        return avatar;
    }

    public String getPasswordHash() {
        return passwordHash;
    }
}
