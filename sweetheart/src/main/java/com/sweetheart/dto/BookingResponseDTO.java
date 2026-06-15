package com.sweetheart.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

public class BookingResponseDTO {

    private Long id;
    private String name;
    private String phone;
    private String cakeName;
    private LocalDate requiredDate;
    private LocalTime requiredTime;
    private String query;
    private String pin;
    private LocalDateTime createdAt;
    private long daysLeft;
    private String urgencyColor;

    public BookingResponseDTO() {
    }

    public BookingResponseDTO(Long id, String name, String phone, String cakeName,
                              LocalDate requiredDate, LocalTime requiredTime,
                              String query, String pin, LocalDateTime createdAt,
                              long daysLeft, String urgencyColor) {
        this.id = id;
        this.name = name;
        this.phone = phone;
        this.cakeName = cakeName;
        this.requiredDate = requiredDate;
        this.requiredTime = requiredTime;
        this.query = query;
        this.pin = pin;
        this.createdAt = createdAt;
        this.daysLeft = daysLeft;
        this.urgencyColor = urgencyColor;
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

    public long getDaysLeft() {
        return daysLeft;
    }

    public void setDaysLeft(long daysLeft) {
        this.daysLeft = daysLeft;
    }

    public String getUrgencyColor() {
        return urgencyColor;
    }

    public void setUrgencyColor(String urgencyColor) {
        this.urgencyColor = urgencyColor;
    }

    @Override
    public String toString() {
        return "BookingResponseDTO{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", phone='" + phone + '\'' +
                ", cakeName='" + cakeName + '\'' +
                ", requiredDate=" + requiredDate +
                ", requiredTime=" + requiredTime +
                ", query='" + query + '\'' +
                ", pin='" + pin + '\'' +
                ", createdAt=" + createdAt +
                ", daysLeft=" + daysLeft +
                ", urgencyColor='" + urgencyColor + '\'' +
                '}';
    }
}