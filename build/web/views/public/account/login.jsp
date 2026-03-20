<%-- 
    Document   : login
    Created on : Mar 9, 2026, 4:30:49 PM
    Author     : Trần Minh Tuấn
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <link rel="stylesheet" href="${pageContext.request.contextPath}/style/login.css">
        <title>Login</title>
    </head>
    <body>
        <div class="container">

            <div class="logo">
                <h1>Mjoy Tech</h1>
                <p>Technology Store Login</p>
            </div>

            <form action="${pageContext.request.contextPath}/Main" method="post">

                <div class="input-group">
                    <label>Account</label>
                    <input type="text" name="account" placeholder="Enter account" required>
                </div>

                <div class="input-group">
                    <label>Password</label>
                    <input type="password" name="password" placeholder="Enter password" required>
                </div>

                <button class="btn" type="submit">Login</button>
                
                ${ERROR}
                
                <input type="hidden" name="action" value="login">
<!--                <input type="hidden" name="service" value="login">-->

                <div class="footer">
                    <p>Don't have account? <a href="${pageContext.request.contextPath}/Main?action=register&service=account">Register</a></p>
                </div>

            </form>

        </div>
    </body>
</html>
