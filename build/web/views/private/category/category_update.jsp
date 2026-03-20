<%-- 
    Document   : category_update
    Created on : Mar 10, 2026, 7:25:56 PM
    Author     : Trần Minh Tuấn
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <link rel="stylesheet"
              href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css">
        <link rel="stylesheet" href="${pageContext.request.contextPath}/style/category_create.css"/>
        <title>Category</title>
    </head>
    <body>
        <div class="form-card">

            <h2>
                <i class="fa-solid fa-plus"></i> Update Category
            </h2>

            <form action="${pageContext.request.contextPath}/Main" method="post">

                <div class="form-group">

                    <label>Category Name</label>

                    <input type="text" placeholder="Enter category name" name="categoryName" value="${requestScope.category.categoryName}">

                </div>

                <div class="form-group">

                    <label>Description</label>

                    <textarea placeholder="Category description" name="memo">${requestScope.category.memo}</textarea>

                </div>

                <div class="buttons">

                    <button class="save-btn">
                        <i class="fa-solid fa-floppy-disk"></i> Save
                    </button>

                    <button type="reset" class="cancel-btn">
                        Cancel
                    </button>

                </div>

                <input type="hidden" name="action" value="update">
                <input type="hidden" name="service" value="category">
                <input type="hidden" name="category" value="${requestScope.category.typeId}">

            </form>

        </div>
    </body>
</html>
