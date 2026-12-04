package com.bickynani.colorshop.model;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "color_bookings")
public class Booking {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private String customerName;
    @Column(nullable = false)
    private String phone;
    private String email;
    @ManyToOne(optional = false, fetch = FetchType.EAGER)
    @JoinColumn(name = "color_product_id")
    private ColorProduct colorProduct;
    @Column(nullable = false)
    private Integer quantity;
    @Column(nullable = false)
    private Integer totalPrice;
    @Column(nullable = false)
    private String address;
    @Column(nullable = false)
    private LocalDate bookingDate;
    @Column(length = 1000)
    private String notes;
    @Column(nullable = false)
    private String status = "CONFIRMED";
    @Column(nullable = false)
    private LocalDateTime createdAt = LocalDateTime.now();

    public Booking() {}
    public Long getId() { return id; }
    public String getCustomerName() { return customerName; }
    public String getPhone() { return phone; }
    public String getEmail() { return email; }
    public ColorProduct getColorProduct() { return colorProduct; }
    public Integer getQuantity() { return quantity; }
    public Integer getTotalPrice() { return totalPrice; }
    public String getAddress() { return address; }
    public LocalDate getBookingDate() { return bookingDate; }
    public String getNotes() { return notes; }
    public String getStatus() { return status; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCustomerName(String v) { customerName = v; }
    public void setPhone(String v) { phone = v; }
    public void setEmail(String v) { email = v; }
    public void setColorProduct(ColorProduct v) { colorProduct = v; }
    public void setQuantity(Integer v) { quantity = v; }
    public void setTotalPrice(Integer v) { totalPrice = v; }
    public void setAddress(String v) { address = v; }
    public void setBookingDate(LocalDate v) { bookingDate = v; }
    public void setNotes(String v) { notes = v; }
}
