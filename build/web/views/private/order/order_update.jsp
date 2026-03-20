<%-- 
    Document   : order_update
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<!DOCTYPE html>
<html>

    <head>

        <meta charset="UTF-8">

        <link rel="stylesheet"
              href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css">

        <link rel="stylesheet"
              href="${pageContext.request.contextPath}/style/order_update.css">

        <title>Update Order</title>

    </head>

    <body>

        <div class="form-card">

            <h2>
                <i class="fa-solid fa-truck"></i>
                Update Order
            </h2>

            <form action="${pageContext.request.contextPath}/Main" method="post">

                <input type="hidden" name="service" value="order">
                <input type="hidden" name="action" value="update">

                <!-- format date -->

                <fmt:formatDate value="${order.orderDate}" pattern="yyyy-MM-dd'T'HH:mm" var="orderDateFmt"/>
                <fmt:formatDate value="${order.shippedDate}" pattern="yyyy-MM-dd'T'HH:mm" var="shipDateFmt"/>


                <div class="form-group">
                    <label>Order ID</label>

                    <input type="text"
                           name="orderId"
                           value="${order.orderId}"
                           readonly>

                </div>


                <div class="form-group">
                    <label>Customer</label>

                    <input type="text"
                           value="${order.account.account}"
                           readonly>

                </div>


                <div class="form-group">
                    <label>Order Date</label>

                    <input type="datetime-local"
                           value="${orderDateFmt}"
                           readonly>

                </div>


                <div class="form-group">
                    <label>Shipping Address</label>

                    <input type="text"
                           name="address"
                           value="${order.shipAddress}" readonly>

                </div>


                <div class="form-group">
                    <label>Shipping Date</label>

                    <c:choose>

                        <c:when test="${order.shippedDate != null}">

                            <input type="datetime-local"
                                   name="shipDate"
                                   value="${shipDateFmt}">

                        </c:when>

                        <c:otherwise>

                            <input type="datetime-local"
                                   name="shipDate">

                        </c:otherwise>

                    </c:choose>

                </div>


                <div class="form-group">

                    <label>Status</label>

                    <select name="status">

                        <option value="0" <c:if test="${order.orderStatus == 0}">selected</c:if>>
                            Pending
                        </option>

                        <option value="1" <c:if test="${order.orderStatus == 1}">selected</c:if>>
                            Shipping
                        </option>

                        <option value="2" <c:if test="${order.orderStatus == 2}">selected</c:if>>
                            Completed
                        </option>

                        <option value="3" <c:if test="${order.orderStatus == 3}">selected</c:if>>
                            Cancelled
                        </option>

                    </select>

                </div>


                <div class="buttons">

                    <button class="btn save">

                        <i class="fa-solid fa-floppy-disk"></i>
                        Save

                    </button>

                    <a href="${pageContext.request.contextPath}/Main?action=list&service=order"
                       class="cancel">

                        Cancel

                    </a>

                </div>

            </form>

        </div>

    </body>

</html>