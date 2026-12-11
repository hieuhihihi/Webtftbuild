package com.example.webtft.dao.impl;

import com.example.webtft.dao.IItemDao;
import com.example.webtft.entity.Item;
import com.example.webtft.hibernateDao.HibernateGenericDao;
import jakarta.persistence.EntityManager;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class ItemDaoImpl extends HibernateGenericDao<Long, Item> implements IItemDao {

    private static final Logger logger = LogManager.getLogger(ItemDaoImpl.class);

    public ItemDaoImpl(final EntityManager entityManager) {
        super(Item.class, entityManager);
    }

    @Override
    public Optional<Item> findByName(String name) {
        logger.debug("Finding Item by name: {}", name);
        return findOneByField("name", name);
    }

    @Override
    public List<Item> getAll() {
        logger.debug("Getting all Items");
        return findAll();
    }
}
