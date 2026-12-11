package com.example.webtft.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "traits")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Trait {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;        // Vd: Vanguard, Ghostly

    private String iconUrl;     // Link ảnh icon
    private String breakpoints; // Vd: "2,4,6"
}