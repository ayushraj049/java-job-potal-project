<%@ page import="java.sql.*" %>
<%@ page import="com.jobportal.utility.DBConnection" %>

<%
String user = (String) session.getAttribute("user");
Integer userId = (Integer) session.getAttribute("userId");

if(user == null){
    response.sendRedirect("login.jsp");
    return;
}
%>

<!DOCTYPE html>
<html>
<head>
    <title>Jobs</title>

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
        <a href="appliedJobs.jsp" class="btn btn-light btn-sm">Applied</a>
        <a href="myJobs.jsp" class="btn btn-light btn-sm">My Jobs</a>
        <a href="LogoutServlet" class="btn btn-danger btn-sm">Logout</a>
    </div>
</nav>

<div class="container mt-4">

<h3 class="mb-3">? Available Jobs</h3>

<!-- SEARCH -->
<form method="get" class="mb-3">
    <input class="form-control" type="text" name="search" placeholder="Search jobs...">
</form>

<%
String msg = request.getParameter("msg");
if("already".equals(msg)){
%>
<p class="text-danger">You already applied</p>
<%
} else if("applied".equals(msg)){
%>
<p class="text-success">Applied successfully</p>
<%
}
%>

<%
String search = request.getParameter("search");

Connection con = DBConnection.getConnection();

String query = "SELECT * FROM jobs";

if(search != null && !search.isEmpty()){
    query = "SELECT * FROM jobs WHERE title LIKE '%" + search + "%'";
}

PreparedStatement ps = con.prepareStatement(query);
ResultSet rs = ps.executeQuery();

while(rs.next()){
%>

<div class="card job-card shadow p-3 mb-3">

    <h5><%= rs.getString("title") %></h5>

    <p class="text-muted mb-1">
        <b><%= rs.getString("company") %></b>
    </p>

    <p class="mb-1">
        <i class="fa fa-map-marker-alt"></i>
        <%= rs.getString("location") %> |

        <i class="fa fa-money-bill"></i>
        <%= rs.getString("salary") %>
    </p>

    <p><%= rs.getString("description") %></p>

    <form action="ApplyJobServlet" method="post">
        <input type="hidden" name="job_id" value="<%= rs.getInt("id") %>">
        <button class="btn btn-success btn-sm">
            <i class="fa fa-paper-plane"></i> Apply
        </button>
    </form>

</div>

<%
}
%>

</div>

</body>
</html>