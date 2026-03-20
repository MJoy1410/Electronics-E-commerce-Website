package controller;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
import entity.Accounts;
import entity.OrderDetails;
import entity.OrderDetailsPK;
import entity.Orders;
import entity.Products;
import java.io.IOException;
import java.io.PrintWriter;
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import service.OrderService;
import service.ProductService;

/**
 *
 * @author Trần Minh Tuấn
 */
@WebServlet(urlPatterns = {"/Order"})
public class OrderController extends HttpServlet {

    OrderService orderService = new OrderService();
    ProductService productService = new ProductService();

    private static String ORDER_LIST = "/views/private/order/order_list.jsp";
    private static String ORDER_ADMIN_DETAIL = "/views/private/order/order_detail.jsp";
    private static String ORDER_ADMIN_UPDATE = "/views/private/order/order_update.jsp";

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
        switch (action) {
            case "history":
                showOrderHistory(request, response);
                break;
            case "detail":
                showOrderDetail(request, response);
                break;
            case "list":
                orderList(request, response);
                break;
            case "detailAdmin":
                orderDetail(request, response);
                break;
            case "update":
                formUpdateOrder(request, response);
                break;
            default:
                throw new AssertionError();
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
        String action = request.getParameter("action");

        if ("checkout".equals(action)) {

            checkout(request, response);
        } else if ("update".equals(action)) {
            updateOrder(request, response);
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

    private void checkout(HttpServletRequest request, HttpServletResponse response)
            throws IOException, ServletException {

        HttpSession session = request.getSession();

        Accounts user = (Accounts) session.getAttribute("user");

        Map<String, Integer> cart
                = (Map<String, Integer>) session.getAttribute("cart");

        if (cart == null || cart.isEmpty()) {

            response.sendRedirect(request.getContextPath() + "/Main?action=list&service=product");
            return;
        }

        String address = request.getParameter("address");

        Orders order = new Orders();

        order.setAccount(user);
        order.setShipAddress(address);
        order.setOrderStatus(0);

        orderService.createOrder(order);

        BigDecimal total = BigDecimal.ZERO;

        for (String productId : cart.keySet()) {

            Products p = productService.getProductById(productId);

            int quantity = cart.get(productId);

            BigDecimal price = p.getPriceAfterDiscount();

            OrderDetails detail = new OrderDetails();

            OrderDetailsPK pk = new OrderDetailsPK(
                    order.getOrderId(),
                    p.getProductId()
            );

            detail.setOrderDetailsPK(pk);

            detail.setOrders(order);
            detail.setProducts(p);
            detail.setQuantity(quantity);
            detail.setPriceAtPurchase(price);

            orderService.createOrderDetail(detail);

            total = total.add(price.multiply(new BigDecimal(quantity)));
        }

        order.setTotalPrice(total);

        orderService.updateOrder(order);

        session.removeAttribute("cart");

        response.sendRedirect(request.getContextPath()+ "/Main?action=history&service=order");
    }

    private void showOrderHistory(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();

        Accounts user = (Accounts) session.getAttribute("user");

        if (user == null) {
            response.sendRedirect(request.getContextPath() + "/login.jsp");
            return;
        }

        List<Orders> orders = orderService.getOrdersByUser(user.getAccount());

        request.setAttribute("orders", orders);

        request.getRequestDispatcher("/views/public/order/order_history.jsp")
                .forward(request, response);
    }

    private void showOrderDetail(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int orderId = Integer.parseInt(request.getParameter("id"));

        Orders order = orderService.getOrderById(orderId);
        
        List<OrderDetails> details = orderService.getOrderDetails(orderId);

        request.setAttribute("order", order);
        request.setAttribute("details", details);

        request.getRequestDispatcher("/views/public/order/order_detail.jsp")
                .forward(request, response);
    }

    private void orderList(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        List<Orders> list = orderService.getAllOrders();

        request.setAttribute("orders", list);

        request.getRequestDispatcher(ORDER_LIST)
                .forward(request, response);
    }

    private void orderDetail(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int id = Integer.parseInt(request.getParameter("id"));

        Orders order = orderService.getOrderById(id);

        List<OrderDetails> details = orderService.getOrderDetails(id);

        request.setAttribute("order", order);
        request.setAttribute("details", details);

        request.getRequestDispatcher(ORDER_ADMIN_DETAIL)
                .forward(request, response);
    }

    private void updateOrder(HttpServletRequest request, HttpServletResponse response)
            throws IOException, ServletException {

        int id = Integer.parseInt(request.getParameter("orderId"));

        Orders order = orderService.getOrderById(id);

        int status = Integer.parseInt(request.getParameter("status"));

        String shipDate = request.getParameter("shipDate");

        order.setOrderStatus(status);

        if (shipDate != null && !shipDate.isEmpty()) {

            order.setShippedDate(
                    java.sql.Timestamp.valueOf(shipDate.replace("T", " ") + ":00")
            );

        }

        orderService.updateOrder(order);

        response.sendRedirect(request.getContextPath()
                + "/Main?action=list&service=order");
    }

    private void formUpdateOrder(HttpServletRequest request, HttpServletResponse response)
            throws IOException, ServletException {
        int id = Integer.parseInt(request.getParameter("order"));

        Orders order = orderService.getOrderById(id);
        request.setAttribute("order", order);
        request.getRequestDispatcher(ORDER_ADMIN_UPDATE).forward(request, response);
    }

}
