package com.example.webtft.dao.impl;

import com.example.webtft.dao.IChampionDao;
import com.example.webtft.entity.Champion;
import com.example.webtft.hibernateDao.HibernateGenericDao;
import jakarta.persistence.EntityManager;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class ChampionDaoImpl extends HibernateGenericDao<Long, Champion> implements IChampionDao {

    private static final Logger logger = LogManager.getLogger(ChampionDaoImpl.class);

    public ChampionDaoImpl(final EntityManager entityManager) {
        super(Champion.class, entityManager);
    }

    @Override
    public Optional<Champion> findByName(String name) {
        logger.debug("Finding Champion by name: {}", name);
        return findOneByField("name", name);
    }

    @Override
    public List<Champion> getAll() {
        logger.debug("Getting all Champions");
        return findAll();
    }
}
