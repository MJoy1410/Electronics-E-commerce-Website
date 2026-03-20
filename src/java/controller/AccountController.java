/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import entity.Accounts;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Date;
import java.util.List;
import java.util.Map;
import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import service.AccountService;

/**
 *
 * @author Trần Minh Tuấn
 */
@WebServlet(name = "AccountController", urlPatterns = {"/Account"})
public class AccountController extends HttpServlet {

    AccountService accountService = new AccountService();

    private static String ACCOUNT_LIST = "views/private/account/account_list.jsp";
    private static String ACCOUNT_FORM_CREATE = "views/private/account/account_create.jsp";
    private static String ACCOUNT_FORM_UPDATE = "views/private/account/account_update.jsp";
    private static String ACCOUNT_ONLINE = "views/private/online/online_users.jsp";
    private static String ACCOUNT_HOMEPAGE = "/views/public/homePage.jsp";
    private static String ACCOUNT_ADMIN = "/views/private/dashboard.jsp";
    private static String ACCOUNT_REGISTER = "/views/public/account/register.jsp";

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
                accountList(request, response);
                break;
            case "add":
                accountAddForm(request, response);
                break;
            case "update":
                accountUpdateForm(request, response);
                break;
            case "online":
                accountOnline(request, response);
                break;
            case "home":
                accountHome(request, response);
                break;
            case "adminPage":
                adminPage(request, response);
                break;
            case "register":
                registerForm(request, response);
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
                addAccount(request, response);
                break;
            case "update":
                updateAccount(request, response);
                break;
            case "delete":
                deleteAccount(request, response);
                break;
            case "use":
                accountUsing(request, response);
                break;
            case "register":
                register(request, response);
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
    public void accountList(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        List<Accounts> list = accountService.getAllAccounts();
        request.setAttribute("list", list);
        request.getRequestDispatcher(ACCOUNT_LIST).forward(request, response);
    }

    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

    private void accountAddForm(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.getRequestDispatcher(ACCOUNT_FORM_CREATE).forward(request, response);
    }

    private void addAccount(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");

        String account = request.getParameter("account");
        String password = request.getParameter("password");
        String firstName = request.getParameter("firstName");
        String lastName = request.getParameter("lastName");
        String phone = request.getParameter("phone");

        Date birthday = null;
        String birthdayStr = request.getParameter("birthday");
        if (birthdayStr != null && !birthdayStr.isEmpty()) {
            birthday = Date.valueOf(birthdayStr); // yyyy-MM-dd
        }

        boolean gender = "1".equals(request.getParameter("gender"));
        boolean isUse = "1".equals(request.getParameter("isUse"));

        int role = Integer.parseInt(request.getParameter("roleInSystem"));

        Accounts a = new Accounts(
                account,
                password,
                lastName,
                firstName,
                birthday,
                gender,
                phone,
                isUse,
                role
        );

        accountService.createAccount(a);
        response.sendRedirect(request.getContextPath() + "/Main?action=list&service=account");

    }

    private void deleteAccount(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String account = request.getParameter("account");
        accountService.deleteAccount(account);
        response.sendRedirect(request.getContextPath() + "/Main?action=list&service=account");
    }

    private void accountUsing(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String account = request.getParameter("account");

        Accounts a = accountService.getAccountById(account);

        if (a != null) {

            if (a.getIsUse()) {
                a.setIsUse(false);
            } else {
                a.setIsUse(true);
            }

            accountService.updateAccount(a);
        }
        response.sendRedirect(request.getContextPath() + "/Main?action=list&service=account");

    }

    private void accountUpdateForm(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String account = request.getParameter("account");
        Accounts a = accountService.getAccountById(account);
        request.setAttribute("account", a);
        request.getRequestDispatcher(ACCOUNT_FORM_UPDATE).forward(request, response);
    }

    private void updateAccount(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");

        // param
        String account = request.getParameter("account");
        String password = request.getParameter("password");
        String firstName = request.getParameter("firstName");
        String lastName = request.getParameter("lastName");
        String phone = request.getParameter("phone");

        // date
        Date birthday = null;
        String birthdayStr = request.getParameter("birthday");
        if (birthdayStr != null && !birthdayStr.isEmpty()) {
            birthday = Date.valueOf(birthdayStr); // yyyy-MM-dd
        }

        // gender and using
        boolean gender = "1".equals(request.getParameter("gender")); // 1=Male
        boolean isUse = "1".equals(request.getParameter("isUse"));  // 1=Active

        // role in system
        int role = Integer.parseInt(request.getParameter("roleInSystem"));

        // sto
        Accounts a = new Accounts(
                account,
                password,
                lastName,
                firstName,
                birthday,
                gender,
                phone,
                isUse,
                role
        );

        // update
        accountService.updateAccount(a);
        response.sendRedirect(request.getContextPath() + "/Main?action=list&service=account");

    }

    private void accountOnline(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        ServletContext app = request.getServletContext();

        List<Accounts> onlineUsers = (List<Accounts>) app.getAttribute("onlineUsers");

        request.setAttribute("onlineUsers", onlineUsers);

        request.getRequestDispatcher(ACCOUNT_ONLINE).forward(request, response);
    }

    private void accountHome(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.sendRedirect(request.getContextPath() + ACCOUNT_HOMEPAGE);
    }

    private void adminPage(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.sendRedirect(request.getContextPath() + ACCOUNT_ADMIN);
    }

    private void registerForm(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.getRequestDispatcher(ACCOUNT_REGISTER).forward(request, response);
    }

    private void register(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String account = request.getParameter("account");
        String pass = request.getParameter("pass");
        String firstName = request.getParameter("firstName");
        String lastName = request.getParameter("lastName");
        String phone = request.getParameter("phone");
        boolean gender = "1".equals(request.getParameter("gender")); // 1=Male
        Date birthday = null;
        String birthdayStr = request.getParameter("birthday");
        if (birthdayStr != null && !birthdayStr.isEmpty()) {
            birthday = Date.valueOf(birthdayStr); // yyyy-MM-dd
        }

        Accounts a = new Accounts(account, pass, lastName, firstName, birthday, gender, phone);
        a.setIsUse(true);      
        a.setRoleInSystem(0);   // role USER

        // Kiem tra trung
        Accounts exist = accountService.getAccountById(account);
        if (exist != null) {
            request.setAttribute("ERROR", "UserName already exists");
            request.getRequestDispatcher(ACCOUNT_REGISTER).forward(request, response);
            return;
        }

        accountService.createAccount(a);

        HttpSession session = request.getSession();
        session.setAttribute("user", a);
        response.sendRedirect(request.getContextPath() + ACCOUNT_HOMEPAGE);

    }

}
