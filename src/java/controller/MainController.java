/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import entity.Accounts;
import entity.Role;
import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 *
 * @author Trần Minh Tuấn
 */
@WebServlet(name = "MainController", urlPatterns = {"/Main"})
public class MainController extends HttpServlet {

    private static String HOMEPAGE = "/views/public/homePage.jsp";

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
        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");

        String action = request.getParameter("action");
        if (action == null) {
            response.sendRedirect(request.getContextPath() + HOMEPAGE);
            return;
        } else if (action.equalsIgnoreCase("login")) {
            request.getRequestDispatcher("Login").forward(request, response);
            return;
        } else if (action.equalsIgnoreCase("logout")) {
            request.getRequestDispatcher("Logout").forward(request, response);
            return;
        }
        String service = request.getParameter("service");

        if (service == null) {
            response.sendRedirect(request.getContextPath() + HOMEPAGE);
            return;
        }

        switch (service) {
            case "account":
                handleAccount(request, response, service, action);
                break;
            case "category":
                handleCategory(request, response, service, action);
                break;
            case "product":
                handleProduct(request, response, service, action);
                break;
            case "cart":
                handleCart(request, response, service, action);
                break;
            case "order":
                handleOrder(request, response, service, action);
                break;
            default:
                response.sendRedirect("error_page.jsp");
        }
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
        processRequest(request, response);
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
        processRequest(request, response);
    }

    public void handleAccount(HttpServletRequest request, HttpServletResponse response, String service, String action)
            throws ServletException, IOException {

        if ("register".equalsIgnoreCase(action)) {
            request.getRequestDispatcher("Account").forward(request, response);
            return;
        }
        Accounts account = (Accounts) request.getSession().getAttribute("user");

        if (Role.canManageAccounts(account)) {
            request.setAttribute("service", service);
            request.setAttribute("action", action);
            request.getRequestDispatcher("Account").forward(request, response);
        }

    }

    public void handleCategory(HttpServletRequest request, HttpServletResponse response, String service, String action)
            throws ServletException, IOException {

        Accounts a = (Accounts) request.getSession().getAttribute("user");
        // Staff can using a list Function
        String notManager = "list";

        if (!Role.canManageAccounts(a) && !"list".equals(action)) {
            response.sendRedirect("access_denied.jsp");
            return;
        }

        request.getRequestDispatcher("Category").forward(request, response);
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

    private void handleProduct(HttpServletRequest request, HttpServletResponse response, String service, String action)
            throws ServletException, IOException {
        Accounts account = (Accounts) request.getSession().getAttribute("user");
        // Staff can using a list Function
        String notManager = "list";

//        if (!Role.canManageProducts(account) && !notManager.equals(action)) {
//            response.sendRedirect("access_denied.jsp");
//            return;
//        }
        request.getRequestDispatcher("Product").forward(request, response);
    }

    private void handleCart(HttpServletRequest request, HttpServletResponse response, String service, String action) throws ServletException, IOException {
        request.getRequestDispatcher("Cart").forward(request, response);
    }

    private void handleOrder(HttpServletRequest request, HttpServletResponse response, String service, String action) throws ServletException, IOException {
        request.getRequestDispatcher("Order").forward(request, response);
    }

}
