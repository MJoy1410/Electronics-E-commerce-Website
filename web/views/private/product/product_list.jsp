<%-- 
    Document   : product_list
    Created on : Mar 10, 2026, 7:52:35 PM
    Author     : Trần Minh Tuấn
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>

<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <link rel="stylesheet"
              href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css">
        <link rel="stylesheet" href="${pageContext.request.contextPath}/style/product_list.css"/>

        <title>Product</title>
    </head>
    <body>
        <%@include file="/views/private/sidebar.jspf"%>
        <!-- MAIN -->

        <div class="main">

            <div class="topbar">

                <h2><i class="fa-solid fa-box"></i> Product Management</h2>

                <form action="Main">
                    <button class="create-btn">
                        <i class="fa-solid fa-plus"></i> Create Product
                    </button>
                    <input type="hidden" name="action" value="add">
                    <input type="hidden" name="service" value="product">
                </form>


            </div>

            <div class="table-container">

                <table>

                    <tr>
                        <th>Image</th>
                        <th>ID</th>
                        <th>Name</th>
                        <th>Category</th>
                        <th>Price</th>
                        <th>Discount</th>
                        <th>Action</th>
                    </tr>

                    <c:forEach var="i" items="${requestScope.list}">
                        <tr>

                            <td>
                                <img src="${pageContext.request.contextPath}/images/${i.productImage}" width="60">
                            </td>

                            <td>${i.productId}</td>

                            <td>${i.productName}</td>

                            <td>${i.typeId.typeId}</td>

                            <td>
                                <span style="text-decoration:line-through; color:gray;">
                                    $<fmt:formatNumber value="${i.price}" type="number"/>

                                </span>
                                <br>
                                <span style="color:red; font-weight:bold;">
                                    $<fmt:formatNumber value="${i.priceAfterDiscount}" type="number"/>
                                </span>
                            </td>

                            <td>${i.discount}%</td>

                            <td class="actions">

                                <!-- UPDATE -->
                                <form action="Main" method="get" style="display:inline;">
                                    <input type="hidden" name="service" value="product">
                                    <input type="hidden" name="action" value="update">
                                    <input type="hidden" name="product" value="${i.productId}">

                                    <button class="btn update">Update</button>
                                </form>

                                <!-- DELETE -->
                                <form action="Main" method="post" style="display:inline;">
                                    <input type="hidden" name="service" value="product">
                                    <input type="hidden" name="action" value="delete">
                                    <input type="hidden" name="product" value="${i.productId}">

                                    <button class="btn delete"
                                            onclick="return confirm('Delete this product?')">
                                        Delete
                                    </button>
                                </form>

                            </td>

                        </tr>
                    </c:forEach>

                </table>

            </div>

        </div>

    </body>
</html>
