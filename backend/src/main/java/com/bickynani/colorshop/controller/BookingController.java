package com.bickynani.colorshop.controller;

import com.bickynani.colorshop.dto.BookingRequest;
import com.bickynani.colorshop.model.Booking;
import com.bickynani.colorshop.model.ColorProduct;
import com.bickynani.colorshop.repository.BookingRepository;
import com.bickynani.colorshop.repository.ColorProductRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/bookings")
public class BookingController {
    private final BookingRepository bookings;
    private final ColorProductRepository colors;
    public BookingController(BookingRepository bookings, ColorProductRepository colors) {
        this.bookings = bookings; this.colors = colors;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Map<String, Object> create(@Valid @RequestBody BookingRequest request) {
        ColorProduct color = colors.findById(request.colorId())
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Selected color not found"));
        Booking booking = new Booking();
        booking.setCustomerName(request.customerName().trim());
        booking.setPhone(request.phone().trim());
        booking.setEmail(request.email() == null ? "" : request.email().trim());
        booking.setColorProduct(color);
        booking.setQuantity(request.quantity());
        booking.setTotalPrice(Math.multiplyExact(color.getPrice(), request.quantity()));
        booking.setAddress(request.address().trim());
        booking.setBookingDate(request.bookingDate());
        booking.setNotes(request.notes() == null ? "" : request.notes().trim());
        Booking saved = bookings.save(booking);
        return Map.of("message", "Booking confirmed successfully", "bookingId", saved.getId(),
                      "totalPrice", saved.getTotalPrice(), "status", saved.getStatus());
    }

    @GetMapping
    public List<Booking> allBookings() {
        return bookings.findAllByOrderByCreatedAtDesc();
    }
}
