package com.labscheduler.controller;

import com.labscheduler.dao.ScheduleDAO;
import com.labscheduler.model.Schedule;
import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

public class ViewScheduleServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        List<Schedule> list = ScheduleDAO.getAllSchedules();
        req.setAttribute("list", list);
        RequestDispatcher rd = req.getRequestDispatcher("viewSchedules.jsp");
        rd.forward(req, resp);
    }
}
