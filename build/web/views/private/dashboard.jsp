<%-- 
    Document   : dashboard
    Created on : Mar 9, 2026, 5:41:11 PM
    Author     : Trần Minh Tuấn
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <link rel="stylesheet" href="${pageContext.request.contextPath}/style/dashboard.css"/>
        <link rel="stylesheet"
              href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css">
        <title>Admin Manager</title>
    </head>
    <body>
        <!-- SIDEBAR -->

        <%@include file="/views/private/sidebar.jspf"%>

        <!-- MAIN -->

        <div class="main">

            <div class="topbar">

                <h2>Dashboard</h2>

                <div class="admin">
                    <i class="fa-solid fa-user"></i> Admin
                </div>

            </div>

            <!-- STAT CARDS -->

            <div class="cards">

                <div class="card">

                    <i class="fa-solid fa-box"></i>

                    

                    <p><a href="${pageContext.request.contextPath}/Main?action=list&service=product"><i></i> Products</a></p>

                </div>


                <div class="card">

                    <i class="fa-solid fa-layer-group"></i>

                    

                    <p><a href="${pageContext.request.contextPath}/Main?action=list&service=category"><i></i> Categories</a></p>

                </div>



                <div class="card">

                    <i class="fa-solid fa-shopping-cart"></i>

                    

                    <p> <a href="${pageContext.request.contextPath}/Main?action=list&service=order"><i></i> Orders</a></p>

                </div>

            </div>


        </div>

    </body>
</html>
