package com.labscheduler.dao;

import com.labscheduler.model.Schedule;
    import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ScheduleDAO {

    public static boolean addSchedule(Schedule s) {
        boolean status = false;
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO schedule(lab, date, time, faculty, subject) VALUES(?,?,?,?,?)");
            ps.setString(1, s.getLab());
            ps.setString(2, s.getDate());
            ps.setString(3, s.getTime());
            ps.setString(4, s.getFaculty());
            ps.setString(5, s.getSubject());
            status = ps.executeUpdate() > 0;
        } catch (Exception e) {}
        return status;
    }

    public static List<Schedule> getAllSchedules() {
        List<Schedule> list = new ArrayList<>();
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement("SELECT * FROM schedule ORDER BY date, time");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Schedule s = new Schedule(
                    rs.getInt("id"),
                    rs.getString("lab"),
                    rs.getString("date"),
                    rs.getString("time"),
                    rs.getString("faculty"),
                    rs.getString("subject")
                );
                list.add(s);
            }
        } catch (Exception e) {}
        return list;
    }

    public static Schedule getScheduleById(int id) {
        Schedule s = null;
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement("SELECT * FROM schedule WHERE id=?");
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                s = new Schedule(
                    rs.getInt("id"),
                    rs.getString("lab"),
                    rs.getString("date"),
                    rs.getString("time"),
                    rs.getString("faculty"),
                    rs.getString("subject")
                );
            }
        } catch (Exception e) {}
        return s;
    }

    public static boolean updateSchedule(Schedule s) {
        boolean status = false;
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(
                "UPDATE schedule SET lab=?, date=?, time=?, faculty=?, subject=? WHERE id=?");
            ps.setString(1, s.getLab());
            ps.setString(2, s.getDate());
            ps.setString(3, s.getTime());
            ps.setString(4, s.getFaculty());
            ps.setString(5, s.getSubject());
            ps.setInt(6, s.getId());
            status = ps.executeUpdate() > 0;
        } catch (Exception e) {}
        return status;
    }

    public static boolean deleteSchedule(int id) {
        boolean status = false;
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement("DELETE FROM schedule WHERE id=?");
            ps.setInt(1, id);
            status = ps.executeUpdate() > 0;
        } catch (Exception e) {}
        return status;
    }

    public static List<Schedule> searchByFaculty(String faculty) {
        List<Schedule> list = new ArrayList<>();
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(
                "SELECT * FROM schedule WHERE faculty LIKE ? ORDER BY date, time");
            ps.setString(1, "%" + faculty + "%");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Schedule s = new Schedule(
                    rs.getInt("id"),
                    rs.getString("lab"),
                    rs.getString("date"),
                    rs.getString("time"),
                    rs.getString("faculty"),
                    rs.getString("subject")
                );
                list.add(s);
            }
        } catch (Exception e) {}
        return list;
    }
}
