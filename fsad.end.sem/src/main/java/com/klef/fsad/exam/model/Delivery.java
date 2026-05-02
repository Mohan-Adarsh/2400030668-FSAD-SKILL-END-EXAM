package com.klef.fsad.exam.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

@Entity
@Table(name = "deliveries")
public class Delivery {

    @Id
    @NotNull(message = "Delivery ID must be provided and cannot be null")
    @Column(name = "delivery_id", nullable = false)
    private Long deliveryId;

    @NotBlank(message = "Name is required")
    @Column(name = "name", nullable = false)
    private String name;

    @NotNull(message = "Date is required")
    @Column(name = "delivery_date", nullable = false)
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate deliveryDate;

    @NotBlank(message = "Status is required")
    @Column(name = "status", nullable = false)
    private String status;

    @Column(name = "address")
    private String address;

    @Column(name = "description")
    private String description;

    public Delivery() {
    }

    public Delivery(Long deliveryId, String name, LocalDate deliveryDate, String status, String address, String description) {
        this.deliveryId = deliveryId;
        this.name = name;
        this.deliveryDate = deliveryDate;
        this.status = status;
        this.address = address;
        this.description = description;
    }

    public Long getDeliveryId() {
        return deliveryId;
    }

    public void setDeliveryId(Long deliveryId) {
        this.deliveryId = deliveryId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public LocalDate getDeliveryDate() {
        return deliveryDate;
    }

    public void setDeliveryDate(LocalDate deliveryDate) {
        this.deliveryDate = deliveryDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
