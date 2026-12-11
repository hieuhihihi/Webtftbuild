package com.example.webtft.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "items")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Item {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;        // Vd: Spear of Shojin

    private String iconUrl;     // Link ảnh trang bị

    @Column(columnDefinition = "TEXT")
    private String description; // Mô tả chỉ số
}
