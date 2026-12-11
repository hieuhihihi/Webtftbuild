package com.example.webtft.dao;

import com.example.webtft.entity.Trait;

import java.util.List;

public interface ITraitDao extends IGenericDao<Long, Trait> {

    List<Trait> getAll();
}
