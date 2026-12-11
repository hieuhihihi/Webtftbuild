package com.example.webtft.entity;

import jakarta.persistence.*;
import lombok.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "comp_units")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CompUnit {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "team_comp_id")
    private TeamComp teamComp;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "champion_id")
    private Champion champion;

    private Integer positionX; // Tọa độ cột (0 -> 6)
    private Integer positionY; // Tọa độ hàng (0 -> 3)
    private Integer starLevel = 1; // 1, 2, 3 sao
    private Boolean isCarry;   // Tướng chủ lực hay không

    @ManyToMany
    @JoinTable(
            name = "comp_unit_items",
            joinColumns = @JoinColumn(name = "comp_unit_id"),
            inverseJoinColumns = @JoinColumn(name = "item_id")
    )
    private List<Item> items = new ArrayList<>();
}