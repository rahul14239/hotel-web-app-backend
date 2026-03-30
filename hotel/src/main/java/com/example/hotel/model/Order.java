package com.example.hotel.model;

import jakarta.persistence.*;
import lombok.*;
import jakarta.persistence.PrePersist;
import java.time.LocalDateTime;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "orders")
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String items;
    private double total;
    private LocalDateTime createdAt;

    @PrePersist
    public void setTime() {
        this.createdAt = LocalDateTime.now();
    }
}
