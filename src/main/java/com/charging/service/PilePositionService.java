package com.charging.service;

import com.charging.entity.PilePosition;

import java.util.List;

public interface PilePositionService {

    List<PilePosition> findAll();

    List<PilePosition> findByStatus(Integer status);

    PilePosition findById(Integer id);

    int add(PilePosition pile);

    int update(PilePosition pile);

    int updateStatus(Integer id, Integer status);

    int delete(Integer id);
}
