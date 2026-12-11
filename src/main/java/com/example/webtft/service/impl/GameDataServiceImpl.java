package com.example.webtft.service.impl;

import com.example.webtft.dao.IChampionDao;
import com.example.webtft.dao.IItemDao;
import com.example.webtft.dao.ITraitDao;
import com.example.webtft.entity.Champion;
import com.example.webtft.entity.Item;
import com.example.webtft.entity.Trait;
import com.example.webtft.service.GameDataService;
import lombok.RequiredArgsConstructor;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class GameDataServiceImpl implements GameDataService {

    private static final Logger logger = LogManager.getLogger(GameDataServiceImpl.class);

    private final IChampionDao championDao;
    private final IItemDao itemDao;
    private final ITraitDao traitDao;

    @Override
    public List<Champion> getAllChampions() {
        logger.info("Fetching all Champions");
        return championDao.getAll();
    }

    @Override
    public List<Item> getAllItems() {
        logger.info("Fetching all Items");
        return itemDao.getAll();
    }

    @Override
    public List<Trait> getAllTraits() {
        logger.info("Fetching all Traits");
        return traitDao.getAll();
    }
}
