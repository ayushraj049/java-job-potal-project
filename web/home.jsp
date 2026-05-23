<%@ page contentType="text/html;charset=UTF-8" %>

<%
String user = (String) session.getAttribute("user");

if(user == null){
    response.sendRedirect("login.jsp");
    return;
}
%>

<!DOCTYPE html>
<html>
<head>
    <title>Home</title>

    <!-- Bootstrap -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">

    <style>
        body {
            background: linear-gradient(to right, #74ebd5, #ACB6E5);
        }
        .card:hover {
            transform: scale(1.05);
            transition: 0.3s;
        }
    </style>
</head>

<body>

<!-- ✅ NAVBAR -->
<nav class="navbar navbar-dark bg-dark px-3">
    <a class="navbar-brand text-white" href="#">JobPortal</a>

    <div>
        <a href="jobs.jsp" class="btn btn-outline-light btn-sm">Jobs</a>
        <a href="appliedJobs.jsp" class="btn btn-outline-light btn-sm">Applied</a>
        <a href="myJobs.jsp" class="btn btn-outline-light btn-sm">My Jobs</a>
        <a href="LogoutServlet" class="btn btn-danger btn-sm">Logout</a>
    </div>
</nav>

<!-- ✅ MAIN DASHBOARD -->
<div class="container mt-5 text-center">

    <h1 class="text-dark">Welcome, <%= user %> 👋</h1>
    <p class="text-muted">Find your dream job or hire talent 🚀</p>

    <div class="row mt-4">

        <div class="col-md-4">
            <div class="card p-4 shadow">
                <h4>💼 Jobs</h4>
                <p>Browse available jobs</p>
                <a href="jobs.jsp" class="btn btn-primary">View Jobs</a>
            </div>
        </div>

        <div class="col-md-4">
            <div class="card p-4 shadow">
                <h4>📄 Applications</h4>
                <p>Check applied jobs</p>
                <a href="appliedJobs.jsp" class="btn btn-info">My Applications</a>
            </div>
        </div>

        <div class="col-md-4">
            <div class="card p-4 shadow">
                <h4>📝 Post Job</h4>
                <p>Post a new job</p>
                <a href="postjob.jsp" class="btn btn-warning">Post Job</a>
            </div>
        </div>

    </div>

</div>

</body>
</html>