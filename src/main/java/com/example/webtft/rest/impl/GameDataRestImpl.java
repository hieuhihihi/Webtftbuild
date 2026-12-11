package com.example.webtft.rest.impl;

import com.example.webtft.entity.Champion;
import com.example.webtft.entity.Item;
import com.example.webtft.entity.Trait;
import com.example.webtft.rest.GameDataRest;
import com.example.webtft.service.GameDataService;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/game-data")
@CrossOrigin(origins = "*", maxAge = 3600)
@RequiredArgsConstructor
public class GameDataRestImpl implements GameDataRest {

    private static final Logger logger = LoggerFactory.getLogger(GameDataRestImpl.class);

    private final GameDataService gameDataService;

    @Override
    public ResponseEntity<List<Champion>> getAllChampions() {
        logger.info("Getting all Champions");
        return ResponseEntity.ok(gameDataService.getAllChampions());
    }

    @Override
    public ResponseEntity<List<Item>> getAllItems() {
        logger.info("Getting all Items");
        return ResponseEntity.ok(gameDataService.getAllItems());
    }

    @Override
    public ResponseEntity<List<Trait>> getAllTraits() {
        logger.info("Getting all Traits");
        return ResponseEntity.ok(gameDataService.getAllTraits());
    }
}
