package com.example.manufacturingbilling.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import java.math.BigDecimal;

@Entity
@Table(name = "parts")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Part {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    @NotBlank
    private String partNo;

    @NotBlank
    private String description;

    @Min(0)
    private Integer stock;

    @DecimalMin("0.0")
    private BigDecimal price;
}
