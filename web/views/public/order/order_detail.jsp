<%-- 
    Document   : order_detail
    Created on : Mar 11, 2026, 11:00:57 PM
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
        <link rel="stylesheet" href="${pageContext.request.contextPath}/style/order_detail.css"/>
        <title>JSP Page</title>
    </head>
    <body>
        <!-- MAIN -->
        <%@include file="/views/public/sidebar.jspf"%>

        <div class="main">

            <h2>
                <i class="fa-solid fa-receipt"></i> Order Detail
            </h2>

            <!-- ORDER INFO -->

            <div class="order-info">

                <h3>Order #${order.orderId}</h3>


                <p class="order-meta">Date: <fmt:formatDate value="${order.orderDate}" pattern="yyyy-MM-dd"/></p>
                <c:choose>
                    <c:when test="${order.orderStatus == 0}">
                        <p class="order-meta">Status: Pending</p>
                    </c:when>

                    <c:when test="${order.orderStatus == 1}">
                        <p class="order-meta">Status: Shipping</p>
                    </c:when>

                    <c:when test="${order.orderStatus == 2}">
                        <p class="order-meta">Status: Completed</p>
                    </c:when>

                    <c:when test="${order.orderStatus == 3}">
                        <p class="order-meta">Status: Canceled</p>
                    </c:when>
                </c:choose>
                <p class="order-meta">Shipping Address: ${order.shipAddress}</p>

            </div>

            <!-- PRODUCT TABLE -->

            <table class="order-table">

                <tr>
                    <th>Product</th>
                    <th>Name</th>
                    <th>Price</th>
                    <th>Quantity</th>
                    <th>Subtotal</th>
                </tr>
                <c:forEach var="i" items="${details}">
                    <tr>

                        <td>
                            <img src="${pageContext.request.contextPath}/images/${i.products.productImage}" 
                                 class="product-img">
                        </td>

                        <td>${i.products.productName}</td>

                        <td>$${i.priceAtPurchase}</td>

                        <td>${i.quantity}</td>

                        <td>
                            <fmt:formatNumber value="${i.subtotal}" type="number"/>
                        </td>

                    </tr>
                </c:forEach>

            </table>


            <div class="summary">

                <p class="total">
                    Total: <fmt:formatNumber value="${order.totalPrice}" type="number"/>
                </p>

            </div>

        </div>
    </body>
</html>
