<%-- 
    Document   : online_users
    Created on : Mar 10, 2026, 10:18:43 PM
    Author     : Trần Minh Tuấn
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <link rel="stylesheet"
              href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css">
        <link rel="stylesheet" href="${pageContext.request.contextPath}/style/online_users.css"/>
        <title>Online Users</title>
    </head>
    <body>
        <%@include file="/views/private/sidebar.jspf"%>
        <!-- MAIN -->

        <!-- MAIN -->

        <div class="main">

            <div class="topbar">

                <h2>
                    <i class="fa-solid fa-user-check"></i> Online Users
                </h2>

            </div>

            <!-- TOTAL -->

            <div class="card">

                Total Online Users: 
                <span class="total">${onlineUsers.size()}</span>

            </div>

            <!-- USER LIST -->
            <div class="user-list">

                <c:forEach var="u" items="${onlineUsers}">

                    <div class="user-item">
                        <i class="fa-solid fa-circle"></i> ${u.lastName} ${u.firstName} 
                    </div>

                </c:forEach>

            </div>

        </div>

    </body>
</html>
