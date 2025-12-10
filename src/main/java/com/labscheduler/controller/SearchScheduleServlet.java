package com.labscheduler.controller;

import com.labscheduler.dao.ScheduleDAO;
import com.labscheduler.model.Schedule;
import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

public class SearchScheduleServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String faculty = req.getParameter("faculty");
        List<Schedule> list = ScheduleDAO.searchByFaculty(faculty);
        req.setAttribute("list", list);
        RequestDispatcher rd = req.getRequestDispatcher("viewSchedules.jsp");
        rd.forward(req, resp);
    }
}
