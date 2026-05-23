<%@ page contentType="text/html;charset=UTF-8" %>

<!DOCTYPE html>
<html>
<head>
    <title>Login</title>

    <!-- Bootstrap -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">

    <style>
        body {
            background: linear-gradient(to right, #74ebd5, #ACB6E5);
        }
        .card {
            border-radius: 15px;
        }
    </style>
</head>

<body>

<div class="container d-flex justify-content-center align-items-center" style="height:100vh;">

    <div class="card p-4 shadow" style="width:400px;">

        <h3 class="text-center mb-3">Login</h3>

        <form action="LoginServlet" method="post">

            <input class="form-control mb-3" type="email" name="email" placeholder="Email" required>

            <input class="form-control mb-3" type="password" name="password" placeholder="Password" required>

            <button class="btn btn-primary w-100">Login</button>

        </form>

        <p class="text-center mt-3">
            Don't have account?
            <a href="register.jsp">Register</a>
        </p>

    </div>

</div>

</body>
</html>