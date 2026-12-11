package com.example.webtft.dao.impl;

import com.example.webtft.dao.ITraitDao;
import com.example.webtft.entity.Trait;
import com.example.webtft.hibernateDao.HibernateGenericDao;
import jakarta.persistence.EntityManager;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class TraitDaoImpl extends HibernateGenericDao<Long, Trait> implements ITraitDao {

    private static final Logger logger = LogManager.getLogger(TraitDaoImpl.class);

    public TraitDaoImpl(final EntityManager entityManager) {
        super(Trait.class, entityManager);
    }

    @Override
    public List<Trait> getAll() {
        logger.debug("Getting all Traits");
        return findAll();
    }
}
