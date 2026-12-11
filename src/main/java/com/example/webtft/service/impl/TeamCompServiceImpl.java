package com.example.webtft.service.impl;

import com.example.webtft.constant.CoreConstants;
import com.example.webtft.converter.CompUnitConverter;
import com.example.webtft.converter.TeamCompConverter;
import com.example.webtft.dao.IChampionDao;
import com.example.webtft.dao.IItemDao;
import com.example.webtft.dao.ITeamCompDao;
import com.example.webtft.entity.Champion;
import com.example.webtft.entity.CompUnit;
import com.example.webtft.entity.Item;
import com.example.webtft.entity.TeamComp;
import com.example.webtft.exception.BusinessException;
import com.example.webtft.exception.ValidationException;
import com.example.webtft.service.TeamCompService;
import com.example.webtft.wrapper.CompUnitRequest;
import com.example.webtft.wrapper.TeamCompRequest;
import com.example.webtft.wrapper.TeamCompResponse;
import lombok.RequiredArgsConstructor;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class TeamCompServiceImpl implements TeamCompService {

    private static final Logger logger = LogManager.getLogger(TeamCompServiceImpl.class);

    private final ITeamCompDao teamCompDao;
    private final IChampionDao championDao;
    private final IItemDao itemDao;
    private final TeamCompConverter teamCompConverter;
    private final CompUnitConverter compUnitConverter;

    @Override
    @Transactional(readOnly = true)
    public List<TeamCompResponse> getAllComps(String keyword) {
        logger.info("Getting all TeamComps with keyword: {}", keyword);
        List<TeamComp> comps = (keyword != null && !keyword.isBlank())
                ? teamCompDao.findByNameContainingIgnoreCase(keyword)
                : teamCompDao.findAll();
        return teamCompConverter.toResponseList(comps);
    }

    @Override
    @Transactional(readOnly = true)
    public TeamCompResponse getCompById(Long id) {
        if (id == null) {
            throw new ValidationException(CoreConstants.ID_CANNOT_BE_NULL);
        }
        logger.info("Getting TeamComp by id: {}", id);
        TeamComp comp = teamCompDao.findById(id)
                .orElseThrow(() -> new BusinessException(CoreConstants.TEAM_COMP_NOT_FOUND + id));
        return teamCompConverter.toResponse(comp);
    }

    @Override
    public TeamCompResponse createComp(TeamCompRequest request) {
        if (request == null) {
            throw new ValidationException(CoreConstants.REQUEST_CANNOT_BE_NULL);
        }
        logger.info("Creating TeamComp: {}", request.getName());
        TeamComp comp = teamCompConverter.toEntity(request);
        List<CompUnit> units = buildCompUnits(request.getUnits(), comp);
        comp.setUnits(units);

        TeamComp savedComp = teamCompDao.create(comp);
        return teamCompConverter.toResponse(savedComp);
    }

    @Override
    public TeamCompResponse updateComp(Long id, TeamCompRequest request) {
        if (id == null || request == null) {
            throw new ValidationException(CoreConstants.REQUEST_CANNOT_BE_NULL);
        }
        logger.info("Updating TeamComp id: {}", id);
        TeamComp existingComp = teamCompDao.findById(id)
                .orElseThrow(() -> new BusinessException(CoreConstants.TEAM_COMP_NOT_FOUND + id));

        teamCompConverter.toEntity(request, existingComp);
        existingComp.getUnits().clear();

        List<CompUnit> updatedUnits = buildCompUnits(request.getUnits(), existingComp);
        existingComp.getUnits().addAll(updatedUnits);

        TeamComp savedComp = teamCompDao.update(existingComp);
        return teamCompConverter.toResponse(savedComp);
    }

    @Override
    public void deleteComp(Long id) {
        if (id == null) {
            throw new ValidationException(CoreConstants.ID_CANNOT_BE_NULL);
        }
        logger.info("Deleting TeamComp id: {}", id);
        if (!teamCompDao.existsById(id)) {
            throw new BusinessException(CoreConstants.TEAM_COMP_NOT_FOUND + id);
        }
        teamCompDao.deleteByPk(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<TeamCompResponse> search(String query, Integer lowerLimit, Integer upperLimit, String orderBy, String orderType) {
        logger.info("Searching TeamComp with query: {}", query);
        if (lowerLimit == null) {
            lowerLimit = 0;
        }
        if (upperLimit == null) {
            upperLimit = 10;
        }
        return teamCompConverter.toResponseList(teamCompDao.search(query, lowerLimit, upperLimit, orderBy, orderType));
    }

    @Override
    @Transactional(readOnly = true)
    public Integer getCount(String query) {
        logger.info("Getting TeamComp count with query: {}", query);
        return teamCompDao.getCount(query);
    }

    private List<CompUnit> buildCompUnits(List<CompUnitRequest> unitRequests, TeamComp comp) {
        if (unitRequests == null) {
            return new ArrayList<>();
        }
        List<CompUnit> units = new ArrayList<>();
        for (CompUnitRequest uReq : unitRequests) {
            Champion champion = championDao.findById(uReq.getChampionId())
                    .orElseThrow(() -> new BusinessException(CoreConstants.CHAMPION_NOT_FOUND + uReq.getChampionId()));

            List<Item> items = new ArrayList<>();
            if (uReq.getItemIds() != null && !uReq.getItemIds().isEmpty()) {
                items = itemDao.findAllById(uReq.getItemIds());
            }

            units.add(compUnitConverter.toEntity(uReq, comp, champion, items));
        }
        return units;
    }
}
