<%-- 
    Document   : order_history
    Created on : Mar 11, 2026, 9:44:46 PM
    Author     : Trần Minh Tuấn
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">    
        <link rel="stylesheet" href="${pageContext.request.contextPath}/style/order_history.css"/>
        <link rel="stylesheet"
              href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css">
        <title>Order History</title>
    </head>
    <body>
        <%@include file="/views/public/sidebar.jspf"%>
        <!-- MAIN -->

        <div class="main">

            <h2 class="title">
                <i class="fa-solid fa-clock-rotate-left"></i> Order History
            </h2>

            <table class="order-table">

                <tr>
                    <th>Order ID</th>
                    <th>Order Date</th>
                    <th>Status</th>
                    <th>Total</th>
                    <th>Detail</th>
                </tr>

                <c:forEach var="o" items="${orders}">
                    <tr>
                        <td>${o.orderId}</td>
                        <td><fmt:formatDate value="${o.orderDate}" pattern="yyyy-MM-dd"/></td>
                        <td>

                            <c:choose>

                                <c:when test="${o.orderStatus == 0}">
                                    <span class="status pending">Pending</span>
                                </c:when>

                                <c:when test="${o.orderStatus == 1}">
                                    <span class="status shipping">Shipping</span>
                                </c:when>

                                <c:when test="${o.orderStatus == 2}">
                                    <span class="status completed">Completed</span>
                                </c:when>

                                <c:when test="${o.orderStatus == 3}">
                                    <span class="status cancelled">Cancelled</span>
                                </c:when>

                            </c:choose>

                        </td>
                        <td>${o.totalPrice}</td>
                        <td>
                            <a href="Main?action=detail&service=order&id=${o.orderId}" class="view-btn">View</a>
                        </td>
                    </tr>
                </c:forEach>

            </table>

        </div>
    </body>
</html>
