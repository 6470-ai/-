package com.example.lab.web;

import com.example.lab.dao.DeviceDao;
import com.example.lab.entity.Device;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

/** 只实现 POST：表单未写 method 时会得到 405。 */
@WebServlet(name = "deviceAdd", urlPatterns = "/device/add")
public class DeviceAddServlet extends HttpServlet {

    private final DeviceDao deviceDao = new DeviceDao();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        Device d = new Device();
        d.setName(req.getParameter("name"));
        d.setDept(req.getParameter("dept"));
        d.setOwner(req.getParameter("owner"));
        d.setStatus(0);
        deviceDao.add(d);
        resp.sendRedirect(req.getContextPath() + "/device/list");
    }
}
