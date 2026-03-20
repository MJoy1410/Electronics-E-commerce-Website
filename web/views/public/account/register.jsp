<%-- 
    Document   : register
    Created on : Mar 15, 2026, 10:36:47 AM
    Author     : Trần Minh Tuấn
--%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <link rel="stylesheet" href="${pageContext.request.contextPath}/style/register.css">

        <link rel="stylesheet"
              href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css">
        <title>Register</title>
    </head>
    <body>
        <div class="register-box">

            <h2>
                <i class="fa-solid fa-user-plus"></i> Register
            </h2>

            <form action="Main" method="post">

                <div class="form-group">
                    <label>First Name</label>
                    <input type="text" name="firstName">
                </div>

                <div class="form-group">
                    <label>Last Name</label>
                    <input type="text" name="lastName">
                </div>

                <div class="form-group">
                    <label>Username</label>
                    <input type="text" name="account">
                </div>

                <div class="form-group">
                    <label>Password</label>
                    <input type="password" name="pass">
                </div>

                <div class="form-group">
                    <label>Birthday</label>
                    <input type="date" name="birthday">
                </div>

                <div class="form-group">
                    <label>Phone</label>
                    <input type="text" name="phone">
                </div>

                <div class="form-group">
                    <label>Gender</label>
                    <select name="gender">
                        <option value="1">Male</option>
                        <option value="0">Female</option>
                    </select>
                </div>

                <button class="register-btn">
                    Register
                </button>

                <input type="hidden" name="action" value="register">
                <input type="hidden" name="service" value="account">

            </form>

            <div class="login-link">
                Already have an account?
                <a href="${pageContext.request.contextPath}/Main?action=login">Login</a>
            </div>

            <c:if test="${ERROR != null}">
                <div class="error-message">
                    ${ERROR}
                </div>
            </c:if>

        </div>

    </body>
</html>
