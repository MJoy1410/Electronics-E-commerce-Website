/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import entity.Categories;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import service.CategoryService;

/**
 *
 * @author Trần Minh Tuấn
 */
@WebServlet(name = "CategoryController", urlPatterns = {"/Category"})
public class CategoryController extends HttpServlet {

    CategoryService categoryService = new CategoryService();
    private static String CATEGORY_LIST = "/views/private/category/category_list.jsp";
    private static String CATEGORY_FORM_CREATE = "/views/private/category/category_create.jsp";
    private static String CATEGORY_FORM_UPDATE = "/views/private/category/category_update.jsp";

    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");

    }

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");

        String action = request.getParameter("action");

        if (action == null) {
            action = "list";
        }

        switch (action) {
            case "list":
                categoryList(request, response);
                break;
            case "add":
                categoryAddForm(request, response);
                break;
            case "update":
                categoryUpdateForm(request, response);
                break;

            default:
                response.sendRedirect(request.getContextPath() + "error_page.jsp");
        }
    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");
        String action = request.getParameter("action");

        if (action == null) {
            action = "list";
        }

        switch (action) {
            case "add":
                categoryAdd(request, response);
                break;
            case "update":
                categoryUpdate(request, response);
                break;
            case "delete":
                categoryDelete(request, response);
                break;

            default:
                response.sendRedirect(request.getContextPath() + "/views/unsupported-feature.jsp");
        }
    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

    private void categoryList(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        List<Categories> list = categoryService.getAllCategories();

        request.setAttribute("list", list);
        request.getRequestDispatcher(CATEGORY_LIST).forward(request, response);
    }

    private void categoryAddForm(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.getRequestDispatcher(CATEGORY_FORM_CREATE).forward(request, response);
    }

    private void categoryAdd(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String cateName = request.getParameter("categoryName");
        String memo = request.getParameter("memo");
        Categories c = null;
        if (memo == null || memo.isEmpty()) {
            c = new Categories(cateName);
        } else {
            c = new Categories(cateName, memo);
        }

        categoryService.createCategory(c);

        response.sendRedirect(request.getContextPath() + "/Main?action=list&service=category");
    }

    private void categoryDelete(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        int cateId = Integer.parseInt(request.getParameter("category"));
        categoryService.deleteCategory(cateId);
        response.sendRedirect(request.getContextPath() + "/Main?action=list&service=category");
    }

    private void categoryUpdateForm(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        int cateId = Integer.parseInt(request.getParameter("category"));
        Categories c = categoryService.getCategoryById(cateId);
        request.setAttribute("category", c);
        request.getRequestDispatcher(CATEGORY_FORM_UPDATE).forward(request, response);

    }

    private void categoryUpdate(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        int cateId = Integer.parseInt(request.getParameter("category"));
        Categories c = categoryService.getCategoryById(cateId);
        String cateName = request.getParameter("categoryName");
        String memo = request.getParameter("memo");
        c.setCategoryName(cateName);
        c.setMemo(memo);
        categoryService.updateCategory(c);
        response.sendRedirect(request.getContextPath() + "/Main?action=list&service=category");

    }

}
