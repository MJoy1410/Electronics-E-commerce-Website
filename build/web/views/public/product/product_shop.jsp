<%-- 
    Document   : product_list
    Created on : Mar 11, 2026, 7:59:14 AM
    Author     : Trần Minh Tuấn
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <link rel="stylesheet" href="${pageContext.request.contextPath}/style/cus_product.css"/>
        <link rel="stylesheet"
              href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css">
        <title>Product</title>
    </head>
    <body>
        <%@include file="/views/public/sidebar.jspf"%>


        <!-- MAIN -->

        <div class="main">

            <h2 class="title">
                <i class="fa-solid fa-store"></i> Product Catalog
            </h2>

            <!-- FILTER -->

            <div class="filter-bar">
                <!--Search-->
                <form action="Main">
                    <input type="text" name="search" class="search-box" placeholder="Search product...">
                    <button class="filter-btn">
                        <i class="fa-solid fa-filter"></i> Search
                    </button>

                    <input type="hidden" name="action" value="search">
                    <input type="hidden" name="service" value="product">
                </form>

                <!--Category Filter-->
                <form action="Main">
                    <select name="searchCategory">
                        <option value="">All Categories</option>
                        <c:forEach var="i" items="${requestScope.listc}">
                            <option value="${i.typeId}">${i.categoryName}</option>
                        </c:forEach>
                    </select>
                    <button class="filter-btn">
                        <i class="fa-solid fa-filter"></i> Search by Category
                    </button>

                    <input type="hidden" name="action" value="searchCategory">
                    <input type="hidden" name="service" value="product">
                </form>

                <!--Sorc by price-->
                <form action="Main">
                    <select name="type">
                        <option value="">Price</option>
                        <option value="asc">Price Ascending</option>
                        <option value="desc">Price Descending</option>
                    </select>

                    <button class="filter-btn">
                        <i class="fa-solid fa-filter"></i> Filter
                    </button>
                    
                    <input type="hidden" name="action" value="sortPrice">
                    <input type="hidden" name="service" value="product">
                </form>


            </div>

            <!-- PRODUCT GRID -->

            <div class="product-grid">
                <c:forEach var="i" items="${requestScope.list}">
                    <div class="product-card">
                        <img src="${pageContext.request.contextPath}/images/${i.productImage}"
                             class="product-img">

                        <h3><a href="${pageContext.request.contextPath}/Main?action=detail&service=product&product=${i.productId}">${i.productName}</a></h3>

                        <span style="text-decoration:line-through; color:gray;" class="price">
                            $<fmt:formatNumber value="${i.price}" type="number"/>
                        </span>
                        <br>
                        <span style="color:red; font-weight:bold;" class="price">
                            $<fmt:formatNumber value="${i.priceAfterDiscount}" type="number"/>
                        </span>

                        <a href="Main?action=add&service=cart&product=${i.productId}" class="cart-btn">
                            <i class="fa-solid fa-cart-plus"></i> Add to Cart
                        </a>

                    </div>
                </c:forEach>


            </div>
    </body>
</html>
