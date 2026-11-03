package com.charging.dao;

import com.charging.entity.PilePosition;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface PilePositionDao {

    List<PilePosition> findAll();

    /** 按状态查询：0空闲 1占用 2故障 */
    List<PilePosition> findByStatus(Integer status);

    PilePosition findById(Integer id);

    int insert(PilePosition pile);

    int update(PilePosition pile);

    /** 更新桩位状态 */
    int updateStatus(@Param("id") Integer id, @Param("status") Integer status);

    /** 按状态统计数量 */
    int countByStatus(Integer status);

    int countAll();

    int deleteById(Integer id);
}
