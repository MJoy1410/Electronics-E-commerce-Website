<%-- 
    Document   : product_create
    Created on : Mar 10, 2026, 8:38:40 PM
    Author     : Trần Minh Tuấn
--%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <link rel="stylesheet"
              href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css">
        <link rel="stylesheet" href="${pageContext.request.contextPath}/style/product_create.css"/>

        <title>Product</title>
    </head>
    <body>
        <div class="form-card">

            <h2>
                <i class="fa-solid fa-box"></i> Product Form
            </h2>

            <form action="${pageContext.request.contextPath}/Main" method="post">

                <div class="form-group">
                    <label>Product ID</label>
                    <input type="text" placeholder="P05" name="productId">
                </div>

                <div class="form-group">
                    <label>Product Name</label>
                    <input type="text" placeholder="Enter product name" name="productName">
                </div>

                <div class="form-group">
                    <label>Image URL</label>
                    <input type="text" placeholder="Image link" name="productImage">
                </div>

                <div class="form-group">
                    <label>Description</label>
                    <textarea placeholder="Product description" name="brief"></textarea>
                </div>

                <div class="row">

                    <div class="form-group">
                        <label>Category</label>
                        <select name="typeId">
                            <c:forEach var="i" items="${requestScope.listc}">
                                <option value="${i.typeId}">${i.categoryName    }</option>
                            </c:forEach>
                            
                        </select>
                    </div>

                    <div class="form-group">
                        <label>Unit</label>
                        <input type="text" value="pcs" name="unit">
                    </div>

                </div>

                <div class="row">

                    <div class="form-group">
                        <label>Price</label>
                        <input type="number" placeholder="Price" name="price">
                    </div>

                    <div class="form-group">
                        <label>Discount (%)</label>
                        <input type="number" placeholder="0 - 100" name="discount">
                    </div>

                </div>

                <div class="buttons">

                    <button class="save-btn">
                        <i class="fa-solid fa-floppy-disk"></i> Save
                    </button>

                    <a href="${pageContext.request.contextPath}/Main?service=product&action=list"
                       class="cancel-btn">
                        Cancel
                    </a>

                </div>

                <input type="hidden" name="service" value="product">
                <input type="hidden" name="action" value="add">
            </form>

        </div>

    </body>
</html>
