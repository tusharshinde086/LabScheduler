package com.labscheduler.controller;

import com.labscheduler.dao.ScheduleDAO;
import com.labscheduler.model.Schedule;
import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;

public class UpdateScheduleServlet extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        int id = Integer.parseInt(req.getParameter("id"));
        String lab = req.getParameter("lab");
        String date = req.getParameter("date");
        String time = req.getParameter("time");
        String faculty = req.getParameter("faculty");
        String subject = req.getParameter("subject");

        Schedule s = new Schedule(id, lab, date, time, faculty, subject);
        ScheduleDAO.updateSchedule(s);

        resp.sendRedirect("viewSchedules");
    }
}
