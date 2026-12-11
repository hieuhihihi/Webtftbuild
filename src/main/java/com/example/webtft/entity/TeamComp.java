package com.example.webtft.entity;

import jakarta.persistence.*;
import lombok.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "team_comps")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TeamComp {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;        // Vd: Vanguard Morgana

    private String tier;        // Bậc: S, A, B, C
    private String playstyle;   // Vd: Fast 9, Reroll
    private String difficulty;  // Vd: Easy, Medium, Hard

    @Column(columnDefinition = "TEXT")
    private String description; // Hướng dẫn cách chơi

    @OneToMany(mappedBy = "teamComp", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<CompUnit> units = new ArrayList<>();
}