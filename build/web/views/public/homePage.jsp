<%-- 
    Document   : homepage
    Created on : Mar 8, 2026, 9:07:54 PM
    Author     : Trần Minh Tuấn
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <link rel="stylesheet" href="${pageContext.request.contextPath}/style/shop.css"/>
        <link rel="stylesheet"
              href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css">
        <title>MJoy Shop</title>
    </head>
    <body>
        <%@include file="/views/public/sidebar.jspf"%>

        <!-- MAIN -->

        <div class="main">

            <div class="intro-card">

                <h1>
                    <i class="fa-solid fa-store"></i> Welcome to Mjoy Tech
                </h1>

                <p>
                    Mjoy Tech is an online technology store where you can find
                    the latest laptops, smartphones and accessories.
                </p>

                <p>
                    Browse our product catalog and add items to your cart
                    to start shopping today.
                </p>

                <a href="${pageContext.request.contextPath}/Main?action=view&service=product" class="shop-btn">
                    <i class="fa-solid fa-bag-shopping"></i> Start Shopping
                </a>

            </div>

        </div>
    </body>
</html>
