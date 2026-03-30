package com.tesla.parts_tracker.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PriceHistory {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Double price;
    private LocalDateTime scanDate;
    private String sourceUrl;

    @ManyToOne
    @JoinColumn(name = "part_id")
    private TeslaPart teslaPart;
}