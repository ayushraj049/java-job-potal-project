<%@ page contentType="text/html;charset=UTF-8" %>

<%
String user = (String) session.getAttribute("user");
String role = (String) session.getAttribute("role");

if(user == null){
    response.sendRedirect("login.jsp");
    return;
}

if(role == null || !role.equals("recruiter")){
    response.sendRedirect("home.jsp");
    return;
}
%>

<!DOCTYPE html>
<html>
<head>
    <title>Post Job</title>

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">

    <style>
        body {
            background: linear-gradient(to right, #74ebd5, #ACB6E5);
        }
    </style>
</head>

<body>

<nav class="navbar navbar-dark bg-dark px-3">
    <a class="navbar-brand text-white" href="home.jsp">JobPortal</a>
</nav>

<div class="container d-flex justify-content-center align-items-center" style="height:90vh;">

    <div class="card p-4 shadow" style="width:500px;">

        <h3 class="text-center mb-3">Post a Job</h3>

        <form action="PostJobServlet" method="post">

            <input class="form-control mb-3" type="text" name="title" placeholder="Job Title" required>

            <textarea class="form-control mb-3" name="description" placeholder="Job Description" required></textarea>

            <input class="form-control mb-3" type="text" name="company" placeholder="Company" required>

            <input class="form-control mb-3" type="text" name="location" placeholder="Location" required>

            <input class="form-control mb-3" type="text" name="salary" placeholder="Salary" required>

            <button class="btn btn-warning w-100">Post Job</button>

        </form>

    </div>

</div>

</body>
</html>