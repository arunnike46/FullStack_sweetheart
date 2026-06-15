package com.sweetheart.dto;

import jakarta.validation.constraints.*;
import java.time.LocalDate;
import java.time.LocalTime;

public class BookingRequestDTO {

    @NotBlank(message = "Name is required")
    @Size(max = 100, message = "Name must be under 100 characters")
    private String name;

    @NotBlank(message = "Phone number is required")
    @Pattern(regexp = "^[+]?[0-9 ]{7,20}$", message = "Invalid phone number")
    private String phone;

    @NotBlank(message = "Cake selection is required")
    private String cakeName;

    @NotNull(message = "Required date is required")
    @Future(message = "Required date must be at least 1 day in the future")
    private LocalDate requiredDate;

    @NotNull(message = "Required time is required")
    private LocalTime requiredTime;

    private String query;

    public BookingRequestDTO() {
    }

    public BookingRequestDTO(String name, String phone, String cakeName,
                             LocalDate requiredDate, LocalTime requiredTime,
                             String query) {
        this.name = name;
        this.phone = phone;
        this.cakeName = cakeName;
        this.requiredDate = requiredDate;
        this.requiredTime = requiredTime;
        this.query = query;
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

    @Override
    public String toString() {
        return "BookingRequestDTO{" +
                "name='" + name + '\'' +
                ", phone='" + phone + '\'' +
                ", cakeName='" + cakeName + '\'' +
                ", requiredDate=" + requiredDate +
                ", requiredTime=" + requiredTime +
                ", query='" + query + '\'' +
                '}';
    }
}