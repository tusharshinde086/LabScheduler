package com.labscheduler.controller;

import com.labscheduler.dao.ScheduleDAO;
import com.labscheduler.model.Schedule;
import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;

public class AddScheduleServlet extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String lab = req.getParameter("lab");
        String date = req.getParameter("date");
        String time = req.getParameter("time");
        String faculty = req.getParameter("faculty");
        String subject = req.getParameter("subject");

        Schedule s = new Schedule(0, lab, date, time, faculty, subject);
        ScheduleDAO.addSchedule(s);

        resp.sendRedirect("viewSchedules");
    }
}
