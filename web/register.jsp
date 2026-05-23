<%@ page contentType="text/html;charset=UTF-8" %>

<!DOCTYPE html>
<html>
<head>
    <title>Register</title>

    <!-- Bootstrap -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
<link href="https://fonts.googleapis.com/css2?family=Poppins&display=swap" rel="stylesheet">
    <style>
        body {
            background: linear-gradient(to right, #74ebd5, #ACB6E5);
            body {
    font-family: 'Poppins', sans-serif;
}
        }
        .card {
            border-radius: 15px;
        }
    </style>
</head>

<body>

<div class="container d-flex justify-content-center align-items-center" style="height:100vh;">

    <div class="card p-4 shadow" style="width:400px;">

        <h3 class="text-center mb-3">Create Account</h3>

        <form action="RegisterServlet" method="post">

            <input class="form-control mb-3" type="text" name="name" placeholder="Full Name" required>

            <input class="form-control mb-3" type="email" name="email" placeholder="Email" required>

            <input class="form-control mb-3" type="password" name="password" placeholder="Password" required>

            <select class="form-control mb-3" name="role">
                <option value="jobseeker">Job Seeker</option>
                <option value="recruiter">Recruiter</option>
            </select>

            <button class="btn btn-success w-100">Register</button>

        </form>

        <p class="text-center mt-3">
            Already have account?
            <a href="login.jsp">Login</a>
        </p>

    </div>

</div>

</body>
</html>