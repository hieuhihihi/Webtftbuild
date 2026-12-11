package com.example.webtft.rest.impl;

import com.example.webtft.rest.TeamCompRest;
import com.example.webtft.service.TeamCompService;
import com.example.webtft.wrapper.TeamCompRequest;
import com.example.webtft.wrapper.TeamCompResponse;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/comps")
@CrossOrigin(origins = "*", maxAge = 3600)
@RequiredArgsConstructor
public class TeamCompRestImpl implements TeamCompRest {

    private static final Logger logger = LoggerFactory.getLogger(TeamCompRestImpl.class);

    private final TeamCompService teamCompService;

    @Override
    public ResponseEntity<List<TeamCompResponse>> getAllComps(String keyword) {
        logger.info("Getting all TeamComps, keyword={}", keyword);
        return ResponseEntity.ok(teamCompService.getAllComps(keyword));
    }

    @Override
    public ResponseEntity<TeamCompResponse> getCompById(Long id) {
        logger.info("Getting TeamComp by id={}", id);
        return ResponseEntity.ok(teamCompService.getCompById(id));
    }

    @Override
    public ResponseEntity<TeamCompResponse> createComp(TeamCompRequest request) {
        logger.info("Creating TeamComp: {}", request != null ? request.getName() : "null");
        TeamCompResponse created = teamCompService.createComp(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @Override
    public ResponseEntity<TeamCompResponse> updateComp(Long id, TeamCompRequest request) {
        logger.info("Updating TeamComp id={}", id);
        return ResponseEntity.ok(teamCompService.updateComp(id, request));
    }

    @Override
    public ResponseEntity<Void> deleteComp(Long id) {
        logger.info("Deleting TeamComp id={}", id);
        teamCompService.deleteComp(id);
        return ResponseEntity.noContent().build();
    }

    @Override
    public ResponseEntity<List<TeamCompResponse>> searchComps(String query, Integer lowerLimit, Integer upperLimit, String orderBy, String orderType) {
        logger.info("Searching TeamComps, query={}", query);
        return ResponseEntity.ok(teamCompService.search(query, lowerLimit, upperLimit, orderBy, orderType));
    }

    @Override
    public ResponseEntity<Integer> getCompCount(String query) {
        logger.info("Getting TeamComp count, query={}", query);
        return ResponseEntity.ok(teamCompService.getCount(query));
    }
}
