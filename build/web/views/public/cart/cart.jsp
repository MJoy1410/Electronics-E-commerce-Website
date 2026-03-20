<%-- 
    Document   : cart.jsp
    Created on : Mar 11, 2026, 7:38:11 PM
    Author     : Trần Minh Tuấn
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <link rel="stylesheet" href="${pageContext.request.contextPath}/style/cart.css"/>
        <link rel="stylesheet"
              href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css">
        <title>Cart</title>
    </head>
    <body>
        <%@include file="/views/public/sidebar.jspf"%>
        <!-- MAIN -->
        <div class="main">

            <h2 class="title">
                <i class="fa-solid fa-cart-shopping"></i> Shopping Cart
            </h2>

            <c:choose>

                <c:when test="${empty sessionScope.cart}">
                    <h3 class="empty-cart">Your cart is empty</h3>
                </c:when>

                <c:otherwise>

                    <table class="cart-table">

                        <tr>
                            <th>Product</th>
                            <th>Name</th>
                            <th>Price</th>
                            <th>Quantity</th>
                            <th>Total</th>
                            <th>Remove</th>
                        </tr>

                        <c:set var="total" value="0"/>

                        <c:forEach var="p" items="${products}">

                            <c:set var="qty" value="${sessionScope.cart[p.productId]}"/>

                            <tr>

                                <td>

                                    <img
                                        src="${pageContext.request.contextPath}/images/${p.productImage}"
                                        class="product-img">

                                </td>

                                <td>

                                    ${p.productName}

                                </td>

                                <td>

                                    $<fmt:formatNumber value="${p.priceAfterDiscount}" type="number"/>

                                </td>

                                <td class="qty">

                                    <input type="number" value="${qty}" min="1">

                                </td>

                                <td>

                                    $<fmt:formatNumber value="${p.priceAfterDiscount * qty}" type="number"/>

                                </td>

                                <td>

                                    <a href="${pageContext.request.contextPath}/Cart?action=remove&product=${p.productId}">

                                        <i class="fa-solid fa-trash remove"></i>

                                    </a>

                                </td>

                            </tr>

                            <c:set var="total" value="${total + (p.priceAfterDiscount * qty)}"/>

                        </c:forEach>

                    </table>

                    <div class="cart-summary">

                        <p class="total">

                            Total:
                            $<fmt:formatNumber value="${total}" type="number"/>

                        </p>

                        <form action="${pageContext.request.contextPath}/Main?action=checkout&service=order" method="post">

                            <input type="hidden" name="action" value="checkout">

                            <input
                                type="text"
                                name="address"
                                placeholder="Shipping address"
                                required>

                            <button class="checkout-btn">

                                <i class="fa-solid fa-credit-card"></i>
                                Checkout

                            </button>

                        </form>

                    </div>

                </c:otherwise>

            </c:choose>

        </div>

    </body>
</html>
