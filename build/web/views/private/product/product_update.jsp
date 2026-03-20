<%-- 
    Document   : product_update
    Created on : Mar 10, 2026, 9:12:30 PM
    Author     : Trần Minh Tuấn
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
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
                    <input type="text" name="productId"
                           value="${product.productId}" readonly>
                </div>

                <div class="form-group">
                    <label>Product Name</label>
                    <input type="text" placeholder="Enter product name" name="productName" value="${product.productName}">
                </div>

                <div class="form-group">
                    <label>Image URL</label>
                    <input type="text" placeholder="Image link" name="productImage" value="${product.productImage}">
                </div>

                <div class="form-group">
                    <label>Description</label>
                    <textarea placeholder="Product description" name="brief">${product.brief}</textarea>
                </div>

                <div class="row">

                    <div class="form-group">
                        <label>Category</label>
                        <select name="typeId">
                            <c:forEach var="i" items="${requestScope.listc}">
                                <option value="${i.typeId}"
                                        ${product.typeId.typeId == i.typeId ? 'selected' : ''}>
                                    ${i.categoryName}
                                </option>
                            </c:forEach>
                        </select>
                    </div>

                    <div class="form-group">
                        <label>Unit</label>
                        <input type="text" name="unit" value="${product.unit}">
                    </div>

                </div>

                <div class="row">

                    <div class="form-group">
                        <label>Price</label>
                        <input type="number" name="price" value="${product.price}">
                    </div>

                    <div class="form-group">
                        <label>Discount (%)</label>
                        <input type="number" name="discount" value="${product.discount}">
                    </div>

                </div>

                <div class="buttons">

                    <button type="submit" class="save-btn">
                        <i class="fa-solid fa-floppy-disk"></i> Save
                    </button>

                    <a href="${pageContext.request.contextPath}/Main?service=product&action=list"
                       class="cancel-btn">
                        Cancel
                    </a>

                </div>

                <input type="hidden" name="service" value="product">
                <input type="hidden" name="action" value="update">
                <input type="hidden" name="product" value="${product.productId}">
            </form>

        </div>
    </body>
</html>
