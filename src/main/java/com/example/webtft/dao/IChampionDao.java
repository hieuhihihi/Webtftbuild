package com.example.webtft.dao;

import com.example.webtft.entity.Champion;

import java.util.List;
import java.util.Optional;

public interface IChampionDao extends IGenericDao<Long, Champion> {

    Optional<Champion> findByName(String name);

    List<Champion> getAll();
}
