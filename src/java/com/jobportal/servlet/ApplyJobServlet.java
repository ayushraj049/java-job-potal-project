package com.jobportal.servlet;

import java.io.IOException;
import javax.servlet.*;
import javax.servlet.http.*;
import java.sql.*;
import com.jobportal.utility.DBConnection;

public class ApplyJobServlet extends HttpServlet {

    protected void doPost(HttpServletRequest req, HttpServletResponse res)
    throws ServletException, IOException {

        int jobId = Integer.parseInt(req.getParameter("job_id"));

        HttpSession session = req.getSession();
        int userId = (int) session.getAttribute("userId");

        try {
            Connection con = DBConnection.getConnection();

            // 🔍 check already applied
            PreparedStatement check = con.prepareStatement(
                "SELECT * FROM applications WHERE user_id=? AND job_id=?"
            );

            check.setInt(1, userId);
            check.setInt(2, jobId);

            ResultSet rs = check.executeQuery();

            if(rs.next()){
                // already applied
                res.sendRedirect("jobs.jsp?msg=already");
            } else {

                // apply
                PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO applications(user_id,job_id,status) VALUES(?,?,?)"
                );

                ps.setInt(1, userId);
                ps.setInt(2, jobId);
                ps.setString(3, "Applied");

                ps.executeUpdate();

                res.sendRedirect("jobs.jsp?msg=applied");
            }

        } catch(Exception e) {
            e.printStackTrace();
        }
    }
}