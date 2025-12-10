package com.labscheduler.controller;

import com.labscheduler.dao.ScheduleDAO;
import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;

public class DeleteScheduleServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        int id = Integer.parseInt(req.getParameter("id"));
        ScheduleDAO.deleteSchedule(id);
        resp.sendRedirect("viewSchedules");
    }
}
