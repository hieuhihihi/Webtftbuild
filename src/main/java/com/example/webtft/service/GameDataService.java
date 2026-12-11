package com.example.webtft.service;

import com.example.webtft.entity.Champion;
import com.example.webtft.entity.Item;
import com.example.webtft.entity.Trait;

import java.util.List;

/**
 * Service cung cấp dữ liệu game ĐTCL (Tướng, Trang bị, Tộc/Hệ).
 */
public interface GameDataService {

    List<Champion> getAllChampions();

    List<Item> getAllItems();

    List<Trait> getAllTraits();
}
