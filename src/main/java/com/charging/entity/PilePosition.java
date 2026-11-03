package com.charging.entity;

import java.util.Date;

/**
 * 充电桩位实体
 * status：0空闲 1占用 2故障
 */
public class PilePosition {

    private Integer id;
    /** 桩位名称 */
    private String pileName;
    /** 安装位置 */
    private String location;
    /** 类型：慢充/快充 */
    private String pileType;
    /** 功率(kW) */
    private Double power;
    /** 单价(元/度) */
    private Double unitPrice;
    /** 0空闲 1占用 2故障 */
    private Integer status;
    private Date createTime;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getPileName() {
        return pileName;
    }

    public void setPileName(String pileName) {
        this.pileName = pileName;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getPileType() {
        return pileType;
    }

    public void setPileType(String pileType) {
        this.pileType = pileType;
    }

    public Double getPower() {
        return power;
    }

    public void setPower(Double power) {
        this.power = power;
    }

    public Double getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(Double unitPrice) {
        this.unitPrice = unitPrice;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public Date getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }
}
