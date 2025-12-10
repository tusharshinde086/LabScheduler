package com.labscheduler.controller;

import com.labscheduler.dao.ScheduleDAO;
import com.labscheduler.model.Schedule;
import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;

public class EditScheduleServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        int id = Integer.parseInt(req.getParameter("id"));
        Schedule s = ScheduleDAO.getScheduleById(id);
        req.setAttribute("schedule", s);
        RequestDispatcher rd = req.getRequestDispatcher("editSchedule.jsp");
        rd.forward(req, resp);
    }
}
