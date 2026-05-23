<%@ page import="java.sql.*" %>
<%@ page import="com.jobportal.utility.DBConnection" %>

<%
Integer userId = (Integer) session.getAttribute("userId");

if(userId == null){
    response.sendRedirect("login.jsp");
    return;
}
%>

<!DOCTYPE html>
<html>
<head>
    <title>My Jobs</title>

    <!-- Bootstrap -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">

    <!-- Font -->
    <link href="https://fonts.googleapis.com/css2?family=Poppins&display=swap" rel="stylesheet">

    <!-- Icons -->
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0/css/all.min.css">

    <style>
        body {
            background: #f2f2f2;
            font-family: 'Poppins', sans-serif;
        }
        .job-card {
            transition: 0.3s;
            border-radius: 12px;
        }
        .job-card:hover {
            transform: scale(1.02);
        }
    </style>
</head>

<body>

<!-- NAVBAR -->
<nav class="navbar navbar-dark bg-primary px-3 shadow">
    <a class="navbar-brand text-white" href="home.jsp">JobPortal</a>

    <div>
        <a href="home.jsp" class="btn btn-light btn-sm">Home</a>
        <a href="jobs.jsp" class="btn btn-light btn-sm">Jobs</a>
        <a href="appliedJobs.jsp" class="btn btn-light btn-sm">Applied</a>
        <a href="LogoutServlet" class="btn btn-danger btn-sm">Logout</a>
    </div>
</nav>

<div class="container mt-4">

<h3 class="mb-3">? My Posted Jobs</h3>

<%
Connection con = DBConnection.getConnection();

PreparedStatement ps = con.prepareStatement(
    "SELECT * FROM jobs WHERE recruiter_id=?"
);

ps.setInt(1, userId);

ResultSet rs = ps.executeQuery();

while(rs.next()){
%>

<div class="card job-card shadow p-3 mb-3">

    <h5><%= rs.getString("title") %></h5>

    <p class="text-muted">
        <b><%= rs.getString("company") %></b>
    </p>

    <p>
        <i class="fa fa-map-marker-alt"></i>
        <%= rs.getString("location") %> |

        <i class="fa fa-money-bill"></i>
        <%= rs.getString("salary") %>
    </p>

    <a href="viewApplicants.jsp?job_id=<%= rs.getInt("id") %>" class="btn btn-primary btn-sm">
        <i class="fa fa-users"></i> View Applicants
    </a>

</div>

<%
}
%>

</div>

</body>
</html>