package com.example.lab.dao;

import com.example.lab.db.DBUtil;
import com.example.lab.entity.Device;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DeviceDao {

    public List<Device> list() {
        List<Device> result = new ArrayList<Device>();
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = DBUtil.getConnection();
            ps = conn.prepareStatement(
                    "select id, name, dept, owner, status, date_format(create_time,'%Y-%m-%d %H:%i') ct "
                    + "from device order by id");
            rs = ps.executeQuery();
            while (rs.next()) {
                Device d = new Device();
                d.setId(rs.getInt("id"));
                d.setName(rs.getString("name"));
                d.setDept(rs.getString("dept"));
                d.setOwner(rs.getString("owner"));
                d.setStatus(rs.getInt("status"));
                d.setCreateTime(rs.getString("ct"));
                result.add(d);
            }
        } catch (SQLException e) {
            throw new RuntimeException("查询设备失败", e);
        } finally {
            DBUtil.close(rs, ps, conn);
        }
        return result;
    }

    public void add(Device d) {
        Connection conn = null;
        PreparedStatement ps = null;
        try {
            conn = DBUtil.getConnection();
            ps = conn.prepareStatement(
                    "insert into device(name, dept, owner, status, create_time) values(?,?,?,?,now())");
            ps.setString(1, d.getName());
            ps.setString(2, d.getDept());
            ps.setString(3, d.getOwner());
            ps.setInt(4, d.getStatus() == null ? 0 : d.getStatus());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("新增设备失败", e);
        } finally {
            DBUtil.close(null, ps, conn);
        }
    }

    public void delete(int id) {
        Connection conn = null;
        PreparedStatement ps = null;
        try {
            conn = DBUtil.getConnection();
            ps = conn.prepareStatement("delete from device where id=?");
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("删除设备失败", e);
        } finally {
            DBUtil.close(null, ps, conn);
        }
    }
}
