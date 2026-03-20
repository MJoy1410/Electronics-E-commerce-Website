<%-- 
    Document   : account_create
    Created on : Mar 9, 2026, 10:06:15 PM
    Author     : Trần Minh Tuấn
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <link rel="stylesheet" href="${pageContext.request.contextPath}/style/account_create.css"/>
        <title>Account</title>
    </head>
    <body>
        <div class="form-container">

            <h2>Create Account</h2>

            <form action="Main" method="post">

                <div class="form-grid">

                    <div class="form-group">
                        <label>Account</label>
                        <input type="text" name="account" placeholder="username">
                    </div>

                    <div class="form-group">
                        <label>Password</label>
                        <input type="password" name="password">
                    </div>

                    <div class="form-group">
                        <label>First Name</label>
                        <input type="text" name="firstName">
                    </div>

                    <div class="form-group">
                        <label>Last Name</label>
                        <input type="text" name="lastName">
                    </div>

                    <div class="form-group">
                        <label>Birthday</label>
                        <input type="date" name="birthday">
                    </div>

                    <div class="form-group">
                        <label>Gender</label>
                        <select name="gender">
                            <option value="1">Male</option>
                            <option value="0">Female</option>
                        </select>
                    </div>

                    <div class="form-group">
                        <label>Phone</label>
                        <input type="text" name="phone">
                    </div>

                    <div class="form-group">
                        <label>Role</label>
                        <select name="roleInSystem">
                            <option value="0">Customer</option>
                            <option value="1">Admin</option>
                            <option value="2">Staff</option>
                        </select>
                    </div>

                    <div class="form-group">
                        <label>Status</label>
                        <select name="isUse">
                            <option value="1">Active</option>
                            <option value="0">Locked</option>
                        </select>
                    </div>

                </div>

                <div class="buttons">
                    <button type="reset" class="cancel">Reset Form</button>
                    <button type="submit" class="save">Save Account</button>
                </div>
                
                <input type="hidden" name="action" value="add">
                <input type="hidden" name="service" value="account">
            </form>

        </div>
    </body>
</html>
