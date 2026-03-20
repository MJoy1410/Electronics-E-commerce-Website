<%-- 
    Document   : account_list
    Created on : Mar 9, 2026, 8:07:59 PM
    Author     : Trần Minh Tuấn
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <link rel="stylesheet"
              href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css">
        <link rel="stylesheet" href="${pageContext.request.contextPath}/style/account_list.css"/>
        <title>Account</title>
    </head>
    <body>
        <!-- SIDEBAR -->

        <%@include file="/views/private/sidebar.jspf"%>

        <!-- MAIN -->

        <div class="main">

            <div class="topbar">

                <h2>Account Management</h2>

                <form action="Main">
                    <button class="create-btn">
                        <i class="fa-solid fa-user-plus"></i> Create Account
                    </button>
                    <input type="hidden" name="action" value="add">
                    <input type="hidden" name="service" value="account">
                </form>


            </div>

            <div class="table-container">

                <table>

                    <tr>
                        <th>Account</th>
                        <th>Full name</th>
                        <th>Birth day</th>
                        <th>Gender</th>
                        <th>Phone</th>
                        <th>Role in system</th>
                        <th>Action</th>
                    </tr>

                    <c:forEach var="i" items="${requestScope.list}">
                        <tr>
                            <td>${i.account}</td>
                            <td>${i.lastName} ${i.firstName}</td>
                            <td>
                                <fmt:formatDate value="${i.birthday}" pattern="dd-MM-yyyy"/>
                            </td>
                            <td>
                                <c:choose>
                                    <c:when test="${i.gender}">Male</c:when>
                                    <c:otherwise>Female</c:otherwise>
                                </c:choose>
                            </td>
                            <td>${i.phone}</td>
                            <td>
                                <c:choose>
                                    <c:when test="${i.roleInSystem == 1}">Admin</c:when>
                                    <c:when test="${i.roleInSystem == 2}">Staff</c:when>
                                    <c:otherwise>User</c:otherwise>
                                </c:choose>
                            </td>
                            <td>

                                <c:url var="urlUpdate" value="Main">
                                    <c:param name="action" value="update"/>
                                    <c:param name="account" value="${i.account}"/>
                                    <c:param name="service" value="account"/>
                                </c:url>

                                <a href="${urlUpdate}" class="btn update">Update</a>


                                <form action="Main" method="post">
                                    <c:choose>
                                        <c:when test="${i.isUse}">
                                            <button type="submit" class="btn deactive" onclick="return confirm('Deactive this account?')">Deactive</button>
                                        </c:when>
                                        <c:otherwise>
                                            <button type="submit" class="btn active" onclick="return confirm('Active this account?')">Active</button>
                                        </c:otherwise>
                                    </c:choose>

                                    <input type="hidden" name="action" value="use">
                                    <input type="hidden" name="service" value="account">
                                    <input type="hidden" name="account" value="${i.account}">
                                </form>



                                <form action="Main" method="post">
                                    <button type="submit" class="btn delete" onclick="return confirm('Delete this account?')">Delete</button>
                                    <input type="hidden" name="action" value="delete">
                                    <input type="hidden" name="service" value="account">
                                    <input type="hidden" name="account" value="${i.account}">
                                </form>
                            </td>
                        </tr>

                    </c:forEach>
                </table>

            </div>

        </div>
    </body>
</html>
