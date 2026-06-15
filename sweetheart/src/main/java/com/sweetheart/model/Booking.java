package com.sweetheart.model;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Entity
@Table(name = "bookings")
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String name;

    @Column(nullable = false, length = 20)
    private String phone;

    @Column(nullable = false, length = 100)
    private String cakeName;

    @Column(nullable = false)
    private LocalDate requiredDate;

    @Column(nullable = false)
    private LocalTime requiredTime;

    @Column(columnDefinition = "TEXT")
    private String query;

    @Column(nullable = false, unique = true, length = 10)
    private String pin;

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    public Booking() {
    }

    public Booking(Long id, String name, String phone, String cakeName,
                   LocalDate requiredDate, LocalTime requiredTime,
                   String query, String pin, LocalDateTime createdAt) {
        this.id = id;
        this.name = name;
        this.phone = phone;
        this.cakeName = cakeName;
        this.requiredDate = requiredDate;
        this.requiredTime = requiredTime;
        this.query = query;
        this.pin = pin;
        this.createdAt = createdAt;
    }

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getCakeName() {
        return cakeName;
    }

    public void setCakeName(String cakeName) {
        this.cakeName = cakeName;
    }

    public LocalDate getRequiredDate() {
        return requiredDate;
    }

    public void setRequiredDate(LocalDate requiredDate) {
        this.requiredDate = requiredDate;
    }

    public LocalTime getRequiredTime() {
        return requiredTime;
    }

    public void setRequiredTime(LocalTime requiredTime) {
        this.requiredTime = requiredTime;
    }

    public String getQuery() {
        return query;
    }

    public void setQuery(String query) {
        this.query = query;
    }

    public String getPin() {
        return pin;
    }

    public void setPin(String pin) {
        this.pin = pin;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    @Override
    public String toString() {
        return "Booking{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", phone='" + phone + '\'' +
                ", cakeName='" + cakeName + '\'' +
                ", requiredDate=" + requiredDate +
                ", requiredTime=" + requiredTime +
                ", query='" + query + '\'' +
                ", pin='" + pin + '\'' +
                ", createdAt=" + createdAt +
                '}';
    }
}