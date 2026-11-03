package com.charging.service.impl;

import com.charging.dao.PilePositionDao;
import com.charging.entity.PilePosition;
import com.charging.service.PilePositionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PilePositionServiceImpl implements PilePositionService {

    @Autowired
    private PilePositionDao pilePositionDao;

    @Override
    public List<PilePosition> findAll() {
        return pilePositionDao.findAll();
    }

    @Override
    public List<PilePosition> findByStatus(Integer status) {
        return pilePositionDao.findByStatus(status);
    }

    @Override
    public PilePosition findById(Integer id) {
        return pilePositionDao.findById(id);
    }

    @Override
    public int add(PilePosition pile) {
        if (pile.getStatus() == null) {
            pile.setStatus(0); // 默认空闲
        }
        return pilePositionDao.insert(pile);
    }

    @Override
    public int update(PilePosition pile) {
        return pilePositionDao.update(pile);
    }

    @Override
    public int updateStatus(Integer id, Integer status) {
        return pilePositionDao.updateStatus(id, status);
    }

    @Override
    public int delete(Integer id) {
        return pilePositionDao.deleteById(id);
    }
}
