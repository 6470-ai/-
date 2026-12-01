package com.example.lab.web;

import com.example.lab.dao.DeviceDao;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet(name = "deviceDelete", urlPatterns = "/device/delete")
public class DeviceDeleteServlet extends HttpServlet {

    private final DeviceDao deviceDao = new DeviceDao();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String id = req.getParameter("id");
        if (id != null && !id.isEmpty()) {
            deviceDao.delete(Integer.parseInt(id));
        }
        resp.sendRedirect(req.getContextPath() + "/device/list");
    }
}
