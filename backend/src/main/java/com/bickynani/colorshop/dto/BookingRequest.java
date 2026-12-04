package com.bickynani.colorshop.dto;

import jakarta.validation.constraints.*;
import java.time.LocalDate;

public record BookingRequest(
    @NotBlank @Size(max = 100) String customerName,
    @NotBlank @Pattern(regexp = "^[0-9+() -]{7,20}$", message = "Enter a valid phone number") String phone,
    @Email @Size(max = 150) String email,
    @NotNull @Positive Long colorId,
    @NotNull @Min(1) @Max(100) Integer quantity,
    @NotBlank @Size(max = 500) String address,
    @NotNull @FutureOrPresent LocalDate bookingDate,
    @Size(max = 1000) String notes
) {}
