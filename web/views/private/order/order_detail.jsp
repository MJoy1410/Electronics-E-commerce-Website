<%-- 
    Document   : order_detail
    Created on : Mar 12, 2026, 11:32:50 PM
    Author     : Trần Minh Tuấn
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <link rel="stylesheet"
              href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css">
        <link rel="stylesheet" href="${pageContext.request.contextPath}/style/order_admin_detail.css"/>
        <title>Manager Order Detail</title>
    </head>
    <body>
        <%@include file="/views/private/sidebar.jspf"%>
        <!-- MAIN -->

        <div class="main">

            <div class="container">

                <h2 class="title">
                    <i class="fa-solid fa-receipt"></i>
                    Order Detail
                </h2>

                <div class="card">

                    <div class="info">

                        <div>
                            <span class="label">Order ID:</span>
                            ${requestScope.order.orderId}
                        </div>

                        <div>
                            <span class="label">Customer:</span>
                            ${requestScope.order.account.account}
                        </div>

                        <div>
                            <span class="label">Order Date:</span>
                            <fmt:formatDate value="${order.orderDate}" pattern="yyyy-MM-dd"/>
                        </div>

                        <div>
                            <span class="label">Status:</span>
                            <c:choose>
                                <c:when test="${order.orderStatus == 0}">
                                    Pending
                                </c:when>

                                <c:when test="${order.orderStatus == 1}">
                                    Shipping
                                </c:when>

                                <c:when test="${order.orderStatus == 2}">
                                    Completed
                                </c:when>

                                <c:when test="${order.orderStatus == 3}">
                                    Canceled
                                </c:when>
                            </c:choose>
                        </div>

                    </div>

                    <table>

                        <tr>
                            <th>Product</th>
                            <th>Price</th>
                            <th>Quantity</th>
                            <th>Subtotal</th>
                        </tr>
                        <c:forEach var="d" items="${details}">
                            <tr>
                                <td>${d.products.productName}</td>
                                <td>
                                    $<fmt:formatNumber value="${d.priceAtPurchase}" type="number"/>
                                </td>
                                <td>
                                    ${d.quantity}
                                </td>
                                <td>

                                    $<fmt:formatNumber
                                        value="${d.priceAtPurchase * d.quantity}"
                                        type="number"/>

                                </td>
                            </tr>
                        </c:forEach>
                    </table>

                    <div class="total">
                        Total: $<fmt:formatNumber value="${order.calculateTotal()}" type="number"/>
                    </div>

                    <a href="${pageContext.request.contextPath}/Main?action=list&service=order" class="btn">Back</a>

                </div>

            </div>

        </div>

    </body>
</html>
