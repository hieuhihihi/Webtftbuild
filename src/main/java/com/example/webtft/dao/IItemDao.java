package com.example.webtft.dao;

import com.example.webtft.entity.Item;

import java.util.List;
import java.util.Optional;

public interface IItemDao extends IGenericDao<Long, Item> {

    Optional<Item> findByName(String name);

    List<Item> getAll();
}
