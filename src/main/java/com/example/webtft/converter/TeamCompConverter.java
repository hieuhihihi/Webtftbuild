package com.example.webtft.converter;

import com.example.webtft.entity.CompUnit;
import com.example.webtft.entity.TeamComp;
import com.example.webtft.wrapper.TeamCompRequest;
import com.example.webtft.wrapper.TeamCompResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Bộ chuyển đổi dữ liệu hai chiều giữa Entity TeamComp và DTO TeamCompRequest/TeamCompResponse.
 */
@Component
@RequiredArgsConstructor
public class TeamCompConverter {

    private final CompUnitConverter compUnitConverter;

    public TeamComp toEntity(TeamCompRequest request) {
        if (request == null) {
            return null;
        }
        TeamComp comp = new TeamComp();
        updateEntity(comp, request);
        return comp;
    }

    public TeamComp toEntity(TeamCompRequest request, TeamComp existingEntity) {
        if (request == null) {
            return existingEntity;
        }
        if (existingEntity == null) {
            existingEntity = new TeamComp();
        }
        updateEntity(existingEntity, request);
        return existingEntity;
    }

    public void updateEntity(TeamComp entity, TeamCompRequest request) {
        entity.setName(request.getName());
        entity.setTier(request.getTier());
        entity.setPlaystyle(request.getPlaystyle());
        entity.setDifficulty(request.getDifficulty());
        entity.setDescription(request.getDescription());
    }

    public TeamCompResponse toResponse(TeamComp entity) {
        if (entity == null) {
            return null;
        }
        List<CompUnit> units = entity.getUnits();
        return TeamCompResponse.builder()
                .id(entity.getId())
                .name(entity.getName())
                .tier(entity.getTier())
                .playstyle(entity.getPlaystyle())
                .difficulty(entity.getDifficulty())
                .description(entity.getDescription())
                .units(compUnitConverter.toResponseList(units))
                .build();
    }

    public List<TeamCompResponse> toResponseList(List<TeamComp> entities) {
        if (entities == null) {
            return Collections.emptyList();
        }
        return entities.stream()
                .filter(e -> e != null)
                .map(this::toResponse)
                .collect(Collectors.toList());
    }
}
