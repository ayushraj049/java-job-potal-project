package com.jobportal.servlet;

import java.io.IOException;
import javax.servlet.*;
import javax.servlet.http.*;
import java.sql.*;
import com.jobportal.utility.DBConnection;

public class UpdateStatusServlet extends HttpServlet {

    protected void doPost(HttpServletRequest req, HttpServletResponse res)
    throws ServletException, IOException {

        int userId = Integer.parseInt(req.getParameter("user_id"));
        int jobId = Integer.parseInt(req.getParameter("job_id"));
        String status = req.getParameter("status");

        try {
            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(
                "UPDATE applications SET status=? WHERE user_id=? AND job_id=?"
            );

            ps.setString(1, status);
            ps.setInt(2, userId);
            ps.setInt(3, jobId);

            ps.executeUpdate();

            res.sendRedirect("viewApplicants.jsp?job_id=" + jobId);

        } catch(Exception e) {
            e.printStackTrace();
        }
    }
}