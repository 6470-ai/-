package com.example.lab.web;

import com.example.lab.dao.DeviceDao;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet(name = "deviceList", urlPatterns = "/device/list")
public class DeviceListServlet extends HttpServlet {

    private final DeviceDao deviceDao = new DeviceDao();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setAttribute("devices", deviceDao.list());
        req.getRequestDispatcher("/WEB-INF/views/list.jsp").forward(req, resp);
    }
}
