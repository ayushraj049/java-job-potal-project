<%@ page import="java.sql.*" %>
<%@ page import="com.jobportal.utility.DBConnection" %>

<%
String jobIdStr = request.getParameter("job_id");

if(jobIdStr == null){
    response.sendRedirect("myJobs.jsp");
    return;
}

int jobId = Integer.parseInt(jobIdStr);
%>

<!DOCTYPE html>
<html>
<head>
    <title>Applicants</title>

    <!-- Bootstrap -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">

    <!-- Icons -->
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0/css/all.min.css">

    <style>
        body {
            background: #f2f2f2;
        }
        .card {
            border-radius: 10px;
        }
    </style>
</head>

<body>

<!-- NAVBAR -->
<nav class="navbar navbar-dark bg-primary px-3">
    <a class="navbar-brand text-white" href="home.jsp">JobPortal</a>
    <div>
        <a href="myJobs.jsp" class="btn btn-light btn-sm">Back</a>
        <a href="LogoutServlet" class="btn btn-danger btn-sm">Logout</a>
    </div>
</nav>

<div class="container mt-4">

<h3>??? Applicants List</h3>
<hr>

<%
Connection con = DBConnection.getConnection();

PreparedStatement ps = con.prepareStatement(
    "SELECT users.id, users.name, users.email, applications.status " +
    "FROM applications " +
    "JOIN users ON applications.user_id = users.id " +
    "WHERE applications.job_id=?"
);

ps.setInt(1, jobId);

ResultSet rs = ps.executeQuery();

while(rs.next()){
%>

<div class="card shadow p-3 mb-3">

    <h5><%= rs.getString("name") %></h5>
    <p><b>Email:</b> <%= rs.getString("email") %></p>
    <p><b>Current Status:</b> <%= rs.getString("status") %></p>

    <!-- STATUS UPDATE FORM -->
    <form action="UpdateStatusServlet" method="post">

        <input type="hidden" name="user_id" value="<%= rs.getInt("id") %>">
        <input type="hidden" name="job_id" value="<%= jobId %>">

        <select name="status" class="form-control mb-2">
            <option value="Pending">Pending</option>
            <option value="Selected">Selected</option>
            <option value="Rejected">Rejected</option>
        </select>

        <button class="btn btn-success btn-sm">
            <i class="fa fa-check"></i> Update
        </button>

    </form>

</div>

<%
}
%>

</div>

</body>
</html>