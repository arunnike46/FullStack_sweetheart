package com.sweetheart.service;

import com.sweetheart.dto.BookingRequestDTO;
import com.sweetheart.dto.BookingResponseDTO;
import com.sweetheart.model.Booking;
import com.sweetheart.repository.BookingRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;

@Service
public class BookingService {

    private final BookingRepository bookingRepository;

    public BookingService(BookingRepository bookingRepository) {
        this.bookingRepository = bookingRepository;
    }

    /* ── CREATE BOOKING ── */
    public BookingResponseDTO createBooking(BookingRequestDTO dto) {

        if (!dto.getRequiredDate().isAfter(LocalDate.now())) {
            throw new IllegalArgumentException(
                    "Booking date must be at least 1 day in the future.");
        }

        Booking booking = new Booking();

        booking.setName(dto.getName());
        booking.setPhone(dto.getPhone());
        booking.setCakeName(dto.getCakeName());
        booking.setRequiredDate(dto.getRequiredDate());
        booking.setRequiredTime(dto.getRequiredTime());
        booking.setQuery(dto.getQuery());
        booking.setPin(generateUniquePin());

        Booking saved = bookingRepository.save(booking);

        return toDTO(saved);
    }

    /* ── GET ALL BOOKINGS ── */
    public List<BookingResponseDTO> getAllBookings() {
        return bookingRepository.findAllByOrderByRequiredDateAsc()
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    /* ── GET BOOKING BY ID ── */
    public BookingResponseDTO getBookingById(Long id) {

        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Booking not found with id: " + id));

        return toDTO(booking);
    }

    /* ── UPDATE BOOKING ── */
    public BookingResponseDTO updateBooking(Long id, BookingRequestDTO dto) {

        Booking existing = bookingRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Booking not found with id: " + id));

        if (!dto.getRequiredDate().isAfter(LocalDate.now())) {
            throw new IllegalArgumentException(
                    "Booking date must be at least 1 day in the future.");
        }

        existing.setName(dto.getName());
        existing.setPhone(dto.getPhone());
        existing.setCakeName(dto.getCakeName());
        existing.setRequiredDate(dto.getRequiredDate());
        existing.setRequiredTime(dto.getRequiredTime());
        existing.setQuery(dto.getQuery());

        Booking updated = bookingRepository.save(existing);

        return toDTO(updated);
    }

    /* ── DELETE BOOKING ── */
    public void deleteBooking(Long id) {

        if (!bookingRepository.existsById(id)) {
            throw new RuntimeException(
                    "Booking not found with id: " + id);
        }

        bookingRepository.deleteById(id);
    }

    /* ── GENERATE UNIQUE PIN ── */
    private String generateUniquePin() {

        String pin;

        do {
            pin = String.valueOf(
                    100000 + new Random().nextInt(900000));
        }
        while (bookingRepository.existsByPin(pin));

        return pin;
    }

    /* ── ENTITY TO DTO ── */
    private BookingResponseDTO toDTO(Booking booking) {

        long daysLeft = ChronoUnit.DAYS.between(
                LocalDate.now(),
                booking.getRequiredDate());

        String color;

        if (daysLeft <= 0) {
            color = "rb";
        } else if (daysLeft == 1) {
            color = "rr";
        } else if (daysLeft == 2) {
            color = "ry";
        } else {
            color = "rg";
        }

        BookingResponseDTO dto = new BookingResponseDTO();

        dto.setId(booking.getId());
        dto.setName(booking.getName());
        dto.setPhone(booking.getPhone());
        dto.setCakeName(booking.getCakeName());
        dto.setRequiredDate(booking.getRequiredDate());
        dto.setRequiredTime(booking.getRequiredTime());
        dto.setQuery(booking.getQuery());
        dto.setPin(booking.getPin());
        dto.setCreatedAt(booking.getCreatedAt());
        dto.setDaysLeft(daysLeft);
        dto.setUrgencyColor(color);

        return dto;
    }

    public BookingRepository getBookingRepository() {
        return bookingRepository;
    }
}