<%-- 
    Document   : product_detail
    Created on : Mar 11, 2026, 7:00:45 PM
    Author     : Trần Minh Tuấn
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <link rel="stylesheet"
              href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css">
        <link rel="stylesheet" href="${pageContext.request.contextPath}/style/product_detail.css"/>
        <title>Product</title>
    </head>
    <body>
        <%@include file="/views/public/sidebar.jspf"%>
        <!-- MAIN -->

        <div class="main">

            <div class="product-detail">

                <div class="product-image">

                    <img src="${pageContext.request.contextPath}/images/${product.productImage}">

                </div>


                <div class="product-info">

                    <h2>${product.productName}</h2>

                    <span style="text-decoration:line-through; color:gray;" class="price">
                        $<fmt:formatNumber value="${product.price}" type="number"/>
                    </span>
                    <br>
                    <span style="color:red; font-weight:bold;" class="price">
                        $<fmt:formatNumber value="${product.priceAfterDiscount}" type="number"/>
                    </span>

                    <p class="category">
                        ${product.typeId.categoryName}
                    </p>

                    <p class="desc">
                        ${product.brief}
                    </p>

                    <div class="qty">

                        <label>Quantity:</label>

                        <input type="number" value="1" min="1">

                    </div>

                    <a href="Main?action=add&service=cart&product=${product.productId}" class="cart-btn">
                        <i class="fa-solid fa-cart-plus"></i> Add to Cart
                    </a>

                </div>

            </div>
            <div class="viewed-section">

                <h3 class="viewed-title">
                    <i class="fa-solid fa-eye"></i> Recently Viewed
                </h3>

                <div class="viewed-grid">
                    <c:forEach var="p" items="${viewedProducts}">
                        <div class="viewed-card">

                            <img src="${pageContext.request.contextPath}/images/${p.productImage}">

                            <h4>${p.productName}</h4>

                            <p class="viewed-price">
                                $<fmt:formatNumber value="${p.priceAfterDiscount}" type="number"/>
                            </p>
                            <a href="Main?action=detail&service=product&product=${p.productId}">
                                View
                            </a>

                        </div>
                    </c:forEach>
                </div>

            </div>
        </div>
    </body>
</html>
