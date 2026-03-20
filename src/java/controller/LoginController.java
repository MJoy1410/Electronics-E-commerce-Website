/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import entity.Accounts;
import entity.Role;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;
import java.util.Map;
import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import repository.AccountRepository;
import service.AccountService;

/**
 *
 * @author Trần Minh Tuấn
 */
@WebServlet(name = "LoginController", urlPatterns = {"/Login"})
public class LoginController extends HttpServlet {

    AccountService service = new AccountService();
    private static String LOGIN = "/views/public/account/login.jsp";
    private static String HOMEPAGE = "/views/public/homePage.jsp";
    private static String DASHBOARD = "/views/private/dashboard.jsp";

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
        request.getRequestDispatcher(LOGIN).forward(request, response);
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
        String account = request.getParameter("account");
        String password = request.getParameter("password");

        HttpSession session = request.getSession();

        if (account == null || account.trim().isEmpty()
                || password == null || password.trim().isEmpty()) {

            request.setAttribute("ERROR", "Invalid account or password");
            request.getRequestDispatcher(LOGIN).forward(request, response);
            return;
        }

        Accounts a = service.login(account, password);

        if (a != null) {

            // lưu user vào session
            session.setAttribute("user", a);

            // ===== USER ONLINE =====
            ServletContext app = request.getServletContext();

//            Map<String, HttpSession> onlineUsers
//                    = (Map<String, HttpSession>) app.getAttribute("onlineUsers");
//
//            if (onlineUsers != null) {
//                onlineUsers.put(a.getAccount(), session);
//            }
            List<Accounts> onlineUsers =  (List<Accounts>) app.getAttribute("onlineUsers");

           
            onlineUsers.add(a);

            // =======================

            if (Role.isAdmin(a.getRoleInSystem())) {

                request.getRequestDispatcher(DASHBOARD).forward(request, response);

            } else if (Role.isUser(a.getRoleInSystem())) {

                request.getRequestDispatcher(HOMEPAGE).forward(request, response);

            } else {

                request.getRequestDispatcher(DASHBOARD).forward(request, response);
            }

        } else {

            request.setAttribute("ERROR", "Invalid account or password");
            request.getRequestDispatcher(LOGIN).forward(request, response);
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

}
