package com.tesla.parts_tracker.model;

import jakarta.persistence.*;
import lombok.*;
import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TeslaPart {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String oemNumber;

    @OneToMany(mappedBy = "teslaPart", cascade = CascadeType.ALL)
    private List<PriceHistory> priceHistories;
}