package com.example.webtft.dao;

/**
 * Interface IGenericDao trong package dao, kế thừa trực tiếp từ
 * com.example.webtft.hibernateDao.IGenericDao.
 */
public interface IGenericDao<Pk, Entity> extends com.example.webtft.hibernateDao.IGenericDao<Pk, Entity> {
}
