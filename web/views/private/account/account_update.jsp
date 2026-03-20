<%-- 
    Document   : account_update
    Created on : Mar 9, 2026, 11:12:30 PM
    Author     : Trần Minh Tuấn
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <link rel="stylesheet" href="${pageContext.request.contextPath}/style/account_create.css"/>
        <title>Account</title>
    </head>
    <body>
        <div class="form-container">

            <h2>Update Account</h2>

            <form action="Main" method="post">

                <div class="form-grid">

                    <div class="form-group">
                        <label>Account</label>
                        <input type="text" name="account" placeholder="username" value="${requestScope.account.account}" readonly>
                    </div>

                    <div class="form-group">
                        <label>Password</label>
                        <input type="password" name="password" value="${requestScope.account.pass}">
                    </div>

                    <div class="form-group">
                        <label>First Name</label>
                        <input type="text" name="firstName" value="${requestScope.account.firstName}">
                    </div>

                    <div class="form-group">
                        <label>Last Name</label>
                        <input type="text" name="lastName" value="${requestScope.account.lastName}">
                    </div>

                    <div class="form-group">
                        <label>Birthday</label>
                        <input type="date" name="birthday"
                               value="<fmt:formatDate value='${requestScope.account.birthday}' pattern='yyyy-MM-dd'/>">
                    </div>

                    <div class="form-group">
                        <label>Gender</label>
                        <select name="gender">
                            <option value="1" ${requestScope.account.gender ? "selected" : ""}>Male</option>
                            <option value="0" ${!requestScope.account.gender ? "selected" : ""}>Female</option>
                        </select>
                    </div>

                    <div class="form-group">
                        <label>Phone</label>
                        <input type="text" name="phone" value="${requestScope.account.phone}">
                    </div>

                    <div class="form-group">
                        <label>Role</label>
                        <select name="roleInSystem">
                            <option value="0" ${requestScope.account.roleInSystem == 0 ? "selected" : ""}>Customer</option>
                            <option value="1" ${requestScope.account.roleInSystem == 1 ? "selected" : ""}>Admin</option>
                            <option value="2" ${requestScope.account.roleInSystem == 2 ? "selected" : ""}>Staff</option>
                        </select>
                    </div>

                    <div class="form-group">
                        <label>Status</label>
                        <select name="isUse">
                            <option value="1" ${requestScope.account.isUse ? "selected" : ""}>Active</option>
                            <option value="0" ${!requestScope.account.isUse ? "selected" : ""}>Locked</option>
                        </select>
                    </div>

                </div>

                <div class="buttons">
                    <button type="submit" class="save">Save Account</button>
                </div>

                <input type="hidden" name="account" value="${requestScope.account.account}">
                <input type="hidden" name="action" value="update">
                <input type="hidden" name="service" value="account">
            </form>

        </div>
    </body>
</html>
