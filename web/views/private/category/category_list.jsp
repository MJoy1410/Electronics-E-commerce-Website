<%-- 
    Document   : category_list
    Created on : Mar 9, 2026, 11:34:33 PM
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
        <link rel="stylesheet" href="${pageContext.request.contextPath}/style/category_list.css"/>
        <title>Category</title>
    </head>
    <body>

        <%@include file="/views/private/sidebar.jspf"%>
        <!-- MAIN -->

        <div class="main">

            <div class="topbar">

                <h2>Category Management</h2>
                <form action="Main">
                    <button  class="create-btn">
                        <i class="fa-solid fa-plus"></i> Create Category
                    </button>
                    <input type="hidden" name="action" value="add">
                    <input type="hidden" name="service" value="category">
                </form>


            </div>

            <div class="table-container">

                <table>

                    <tr>
                        <th>ID</th>
                        <th>Category Name</th>
                        <th>Description</th>
                        <th>Action</th>
                    </tr>


                    <c:forEach var="i" items="${requestScope.list}">
                        <tr>
                            <td>${i.typeId}</td>
                            <td>${i.categoryName}</td>
                            <td>${i.memo}</td>
                            <td>
                                <form action="Main" method="post">
                                    <button type="submit" class="btn delete" onclick="return confirm('Delete this category?')">Delete</button>
                                    <input type="hidden" name="action" value="delete">
                                    <input type="hidden" name="service" value="category">
                                    <input type="hidden" name="category" value="${i.typeId}">
                                </form>

                                <form action="Main">
                                    <button type="submit" class="btn update" onclick="return confirm('Update this category?')">Update</button>
                                    <input type="hidden" name="action" value="update">
                                    <input type="hidden" name="service" value="category">
                                    <input type="hidden" name="category" value="${i.typeId}">
                                </form>

                            </td>
                        </tr>
                    </c:forEach>


                </table>

            </div>

        </div>

    </body>
</html>
