<%-- 
    Document   : order_list
    Created on : Mar 12, 2026, 11:02:32 PM
    Author     : Trần Minh Tuấn
--%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <link rel="stylesheet"
              href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css">
        <link rel="stylesheet" href="${pageContext.request.contextPath}/style/order_list.css"/>
        <title>Order</title>
    </head>
    <body>
        <%@include file="/views/private/sidebar.jspf"%>
        <!-- MAIN -->

        <div class="main">

            <h2 class="title">
                <i class="fa-solid fa-cart-shopping"></i>
                Order Management
            </h2>

            <div class="table-container">

                <table>

                    <tr>
                        <th>Order ID</th>
                        <th>Customer</th>
                        <th>Order Date</th>
                        <th>Shipping Date</th>
                        <th>Total</th>
                        <th>Status</th>
                        <th>Action</th>
                    </tr>
                    <c:forEach var="i" items="${requestScope.orders}">
                        <tr>

                            <td>${i.orderId}</td>
                            <td>${i.account.account}</td>
                            <td><fmt:formatDate value="${i.orderDate}" pattern="yyyy-MM-dd"/></td>
                            <td>
                                <c:if test="${i.shippedDate != null}">
                                    <fmt:formatDate value="${i.shippedDate}" pattern="yyyy-MM-dd"/>
                                </c:if>
                            </td>
                            <td>
                                $<fmt:formatNumber value="${i.totalPrice}" type="number"/>
                            </td>


                            <td>
                                <c:choose>
                                    <c:when test="${i.orderStatus == 0}">
                                        <p class="status pending">Pending</p>
                                    </c:when>

                                    <c:when test="${i.orderStatus == 1}">
                                        <p class="status shipping">Shipping</p>
                                    </c:when>

                                    <c:when test="${i.orderStatus == 2}">
                                        <p class="status completed">Completed</p>
                                    </c:when>

                                    <c:when test="${i.orderStatus == 3}">
                                        <p class="status cancelled">Canceled</p>
                                    </c:when>
                                </c:choose>
                            </td>


                            <td>
                                <a href="${pageContext.request.contextPath}/Main?action=detailAdmin&service=order&id=${i.orderId}" class="btn detail">
                                    <i class="fa-solid fa-eye"></i> Detail
                                </a>

                                <a href="${pageContext.request.contextPath}/Main?action=update&service=order&order=${i.orderId}" class="btn update">
                                    Update
                                </a>
                            </td>

                        </tr>
                    </c:forEach>

                </table>

            </div>

        </div>


    </body>
</html>
