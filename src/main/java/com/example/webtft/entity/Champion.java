package com.example.webtft.entity;

import jakarta.persistence.*;
import lombok.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "champions")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Champion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;      // Vd: Morgana, Alune

    private Integer cost;     // Giá tiền: 1 -> 5
    private String avatarUrl; // Link ảnh tướng

    @ManyToMany
    @JoinTable(
            name = "champion_traits",
            joinColumns = @JoinColumn(name = "champion_id"),
            inverseJoinColumns = @JoinColumn(name = "trait_id")
    )
    private List<Trait> traits = new ArrayList<>();
}
