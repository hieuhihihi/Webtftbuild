package com.example.webtft.dao;

import com.example.webtft.entity.TeamComp;

import java.util.List;

public interface ITeamCompDao extends IGenericDao<Long, TeamComp> {

    List<TeamComp> findByNameContainingIgnoreCase(String keyword);

    List<TeamComp> search(String query, Integer lowerLimit, Integer upperLimit, String orderBy, String orderType);

    Integer getCount(String query);
}
