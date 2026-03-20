/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import entity.Products;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;
import java.util.Map;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import service.CartService;
import service.ProductService;

/**
 *
 * @author Trần Minh Tuấn
 */
@WebServlet(name = "CartController", urlPatterns = {"/Cart"})
public class CartController extends HttpServlet {

    CartService cartService = new CartService();
    ProductService productService = new ProductService();

    private static String CART_LIST = "/views/public/cart/cart.jsp";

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
        String action = request.getParameter("action");

        if (action == null) {
            action = "list";
        }

        switch (action) {

            case "add":
                addToCart(request, response);
                break;
            case "remove":
                removeItem(request, response);
                break;
            case "clear":
                clearCart(request, response);
                break;
            case "list":
                listCart(request, response);
                break;

            default:
                request.getRequestDispatcher(CART_LIST)
                        .forward(request, response);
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
        processRequest(request, response);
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

    private void removeItem(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        String id = request.getParameter("product");

        HttpSession session = request.getSession();

        Map<String, Integer> cart
                = (Map<String, Integer>) session.getAttribute("cart");

        if (cart != null) {
            cartService.removeItem(cart, id);
        }

        response.sendRedirect(request.getContextPath() + "/Main?action=list&service=cart");
    }

    private void clearCart(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        HttpSession session = request.getSession();

        session.removeAttribute("cart");

        response.sendRedirect(request.getContextPath() + "/Main?action=list&service=cart");
    }

    private void addToCart(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        String id = request.getParameter("product");

        HttpSession session = request.getSession();

        Map<String, Integer> cart
                = (Map<String, Integer>) session.getAttribute("cart");

        cart = cartService.getCart(cart);

        cartService.addToCart(cart, id);

        session.setAttribute("cart", cart);

        response.sendRedirect(request.getContextPath() + "/Main?action=view&service=product");
    }

    private void listCart(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        HttpSession session = request.getSession();

        Map<String, Integer> cart
                = (Map<String, Integer>) session.getAttribute("cart");

        if (cart != null && !cart.isEmpty()) {

            List<Products> list
                    = productService.getProductsByIds(cart.keySet());

            request.setAttribute("products", list);
        }

        request.getRequestDispatcher(CART_LIST)
                .forward(request, response);
    }

}
