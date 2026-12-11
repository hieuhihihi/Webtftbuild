package com.example.webtft.dao.impl;

import com.example.webtft.dao.ITeamCompDao;
import com.example.webtft.entity.TeamComp;
import com.example.webtft.hibernateDao.HibernateGenericDao;
import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import jakarta.persistence.TypedQuery;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.stereotype.Repository;

import java.util.Collections;
import java.util.List;
import java.util.Map;

@Repository
public class TeamCompDaoImpl extends HibernateGenericDao<Long, TeamComp> implements ITeamCompDao {

    private static final Logger logger = LogManager.getLogger(TeamCompDaoImpl.class);

    public TeamCompDaoImpl(final EntityManager entityManager) {
        super(TeamComp.class, entityManager);
    }

    @Override
    public List<TeamComp> findByNameContainingIgnoreCase(String keyword) {
        logger.info("Searching TeamComp by keyword: {}", keyword);
        if (keyword == null || keyword.isBlank()) {
            return findAll();
        }
        String jpql = "SELECT t FROM TeamComp t WHERE LOWER(t.name) LIKE LOWER(:keyword)";
        return findByJpql(jpql, Map.of("keyword", "%" + keyword.trim() + "%"));
    }

    @Override
    public List<TeamComp> search(String query, Integer lowerLimit, Integer upperLimit, String orderBy, String orderType) {
        logger.info("Searching TeamComp with query: {}, lowerLimit: {}, upperLimit: {}, orderBy: {}, orderType: {}",
                query, lowerLimit, upperLimit, orderBy, orderType);

        StringBuilder jpql = new StringBuilder("SELECT t FROM TeamComp t WHERE 1=1");
        boolean hasQuery = (query != null && !query.trim().isEmpty() && !"null".equalsIgnoreCase(query.trim()));

        if (hasQuery) {
            jpql.append(" AND (LOWER(t.name) LIKE LOWER(:query) OR LOWER(t.tier) LIKE LOWER(:query) OR LOWER(t.playstyle) LIKE LOWER(:query))");
        }

        if (orderBy != null && !orderBy.isBlank() && !"null".equalsIgnoreCase(orderBy.trim())) {
            String dir = "desc".equalsIgnoreCase(orderType) ? "DESC" : "ASC";
            jpql.append(" ORDER BY t.").append(orderBy.trim()).append(" ").append(dir);
        } else {
            jpql.append(" ORDER BY t.id DESC");
        }

        TypedQuery<TeamComp> q = getEntityManager().createQuery(jpql.toString(), TeamComp.class);
        if (hasQuery) {
            q.setParameter("query", "%" + query.trim() + "%");
        }
        if (lowerLimit != null && lowerLimit >= 0) {
            q.setFirstResult(lowerLimit);
        }
        if (upperLimit != null && upperLimit > 0) {
            q.setMaxResults(upperLimit);
        }

        return q.getResultList();
    }

    @Override
    public Integer getCount(String query) {
        logger.info("Getting TeamComp count");
        try {
            StringBuilder jpql = new StringBuilder("SELECT COUNT(t) FROM TeamComp t WHERE 1=1");
            boolean hasQuery = (query != null && !query.trim().isEmpty() && !"null".equalsIgnoreCase(query.trim()));
            if (hasQuery) {
                jpql.append(" AND (LOWER(t.name) LIKE LOWER(:query) OR LOWER(t.tier) LIKE LOWER(:query) OR LOWER(t.playstyle) LIKE LOWER(:query))");
            }
            TypedQuery<Long> countQuery = getEntityManager().createQuery(jpql.toString(), Long.class);
            if (hasQuery) {
                countQuery.setParameter("query", "%" + query.trim() + "%");
            }
            return countQuery.getSingleResult().intValue();
        } catch (NoResultException e) {
            return 0;
        }
    }
}
