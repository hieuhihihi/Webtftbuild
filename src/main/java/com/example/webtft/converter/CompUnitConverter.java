package com.example.webtft.converter;

import com.example.webtft.entity.Champion;
import com.example.webtft.entity.CompUnit;
import com.example.webtft.entity.Item;
import com.example.webtft.entity.TeamComp;
import com.example.webtft.wrapper.CompUnitRequest;
import com.example.webtft.wrapper.CompUnitResponse;
import org.springframework.stereotype.Component;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Bộ chuyển đổi dữ liệu hai chiều giữa Entity CompUnit và DTO CompUnitRequest/CompUnitResponse.
 */
@Component
public class CompUnitConverter {

    public CompUnit toEntity(CompUnitRequest request, TeamComp teamComp, Champion champion, List<Item> items) {
        if (request == null) {
            return null;
        }
        CompUnit unit = new CompUnit();
        unit.setTeamComp(teamComp);
        unit.setChampion(champion);
        unit.setPositionX(request.getPositionX());
        unit.setPositionY(request.getPositionY());
        unit.setStarLevel(request.getStarLevel() != null ? request.getStarLevel() : 1);
        unit.setIsCarry(request.getIsCarry() != null ? request.getIsCarry() : false);
        unit.setItems(items != null ? items : Collections.emptyList());
        return unit;
    }

    public CompUnitResponse toResponse(CompUnit entity) {
        if (entity == null) {
            return null;
        }
        return CompUnitResponse.builder()
                .id(entity.getId())
                .championId(entity.getChampion().getId())
                .championName(entity.getChampion().getName())
                .cost(entity.getChampion().getCost())
                .avatarUrl(entity.getChampion().getAvatarUrl())
                .positionX(entity.getPositionX())
                .positionY(entity.getPositionY())
                .starLevel(entity.getStarLevel() != null ? entity.getStarLevel() : 1)
                .isCarry(entity.getIsCarry())
                .items(entity.getItems())
                .build();
    }

    public List<CompUnitResponse> toResponseList(List<CompUnit> entities) {
        if (entities == null) {
            return Collections.emptyList();
        }
        return entities.stream()
                .filter(u -> u != null)
                .map(this::toResponse)
                .collect(Collectors.toList());
    }
}
