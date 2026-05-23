package com.jobportal.servlet;

import java.io.IOException;
import javax.servlet.*;
import javax.servlet.http.*;
import java.sql.*;
import com.jobportal.utility.DBConnection;

public class PostJobServlet extends HttpServlet {

    protected void doPost(HttpServletRequest req, HttpServletResponse res)
    throws ServletException, IOException {

        HttpSession session = req.getSession();
        String role = (String) session.getAttribute("role");

        // 🔒 Only recruiter allowed
        if(role == null || !role.equals("recruiter")){
            res.sendRedirect("home.jsp");
            return;
        }

        String title = req.getParameter("title");
        String desc = req.getParameter("description");
        String company = req.getParameter("company");
        String location = req.getParameter("location");
        String salary = req.getParameter("salary");

        int recruiterId = (int) session.getAttribute("userId");

        try {
            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO jobs(title,description,company,location,salary,recruiter_id) VALUES(?,?,?,?,?,?)"
            );

            ps.setString(1, title);
            ps.setString(2, desc);
            ps.setString(3, company);
            ps.setString(4, location);
            ps.setString(5, salary);
            ps.setInt(6, recruiterId);

            ps.executeUpdate();

            res.sendRedirect("jobs.jsp");

        } catch(Exception e) {
            e.printStackTrace();
        }
    }
}