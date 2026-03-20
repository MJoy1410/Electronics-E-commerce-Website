/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import entity.Accounts;
import entity.Categories;
import entity.Products;
import entity.Role;
import java.io.IOException;
import java.io.PrintWriter;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import service.CategoryService;
import service.ProductService;

/**
 *
 * @author Trần Minh Tuấn
 */
@WebServlet(name = "ProductController", urlPatterns = {"/Product"})
public class ProductController extends HttpServlet {

    ProductService productService = new ProductService();
    CategoryService categoryService = new CategoryService();

    private static String PRODUCT_LIST = "views/private/product/product_list.jsp";
    private static String PRODUCT_FORM_CREATE = "views/private/product/product_create.jsp";
    private static String PRODUCT_FORM_UPDATE = "views/private/product/product_update.jsp";
    private static String PRODUCT_LIST_CUST = "views/public/product/product_shop.jsp";
    private static String PRODUCT_DETAIL = "views/public/product/product_detail.jsp";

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
                productList(request, response);
                break;
            case "view":
                productView(request, response);
                break;
            case "add":
                productAddForm(request, response);
                break;
            case "update":
                productUpdateForm(request, response);
                break;
            case "detail":
                productDetail(request, response);
                break;
            case "search":
                productSearch(request, response);
                break;
            case "searchCategory":
                productCategory(request, response);
                break;
            case "sortPrice":
                productSortPrice(request, response);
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
                addProduct(request, response);
                break;
            case "update":
                updateProduct(request, response);
                break;
            case "delete":
                deleteProduct(request, response);
                break;

            default:
                response.sendRedirect(request.getContextPath() + "error_page.jsp");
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

    private void productList(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession();

        Accounts a = (Accounts) session.getAttribute("user");

        if (Role.isUser(a.getRoleInSystem())) {
            List<Products> list = productService.getAllProducts();
            request.setAttribute("list", list);
            request.getRequestDispatcher(PRODUCT_LIST_CUST).forward(request, response);
        } else {
            List<Products> list = productService.getAllProducts();
            request.setAttribute("list", list);
            request.getRequestDispatcher(PRODUCT_LIST).forward(request, response);
        }

    }

    private void productAddForm(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<Categories> listc = categoryService.getAllCategories();
        request.setAttribute("listc", listc);
        
        request.getRequestDispatcher(PRODUCT_FORM_CREATE).forward(request, response);
    }

    private void addProduct(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String productId = request.getParameter("productId");
        String productName = request.getParameter("productName");
        String productImage = request.getParameter("productImage");
        String brief = request.getParameter("brief");

        int typeId = Integer.parseInt(request.getParameter("typeId"));
        String unit = request.getParameter("unit");

        String priceStr = request.getParameter("price");
        BigDecimal price = BigDecimal.ZERO;

        if (priceStr != null && !priceStr.isEmpty()) {
            price = new BigDecimal(priceStr);
        }
        String discountStr = request.getParameter("discount");
        int discount = 0;

        if (discountStr != null && !discountStr.isEmpty()) {
            discount = Integer.parseInt(discountStr);
        }

        // account lấy từ session (user đang login)
        Accounts account = (Accounts) request.getSession().getAttribute("user");
        Categories c = new CategoryService().getCategoryById(typeId);

        Products p = new Products();
        p.setProductId(productId);
        p.setProductName(productName);
        p.setProductImage(productImage);
        p.setBrief(brief);
        p.setTypeId(c);
        p.setAccount(account);
        p.setUnit(unit);
        p.setPrice(price);
        p.setDiscount(discount);

        productService.createProduct(p);

        response.sendRedirect(request.getContextPath() + "/Main?service=product&action=list");
    }

    private void deleteProduct(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String productId = request.getParameter("product");

        productService.deleteProduct(productId);

        response.sendRedirect(request.getContextPath()
                + "/Main?service=product&action=list");
    }

    private void productUpdateForm(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<Categories> listc = categoryService.getAllCategories();
        request.setAttribute("listc", listc);

        String productId = request.getParameter("product");

        Products p = productService.getProductById(productId);
        request.setAttribute("product", p);
        request.getRequestDispatcher(PRODUCT_FORM_UPDATE).forward(request, response);
    }

    private void updateProduct(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String productId = request.getParameter("product");
        String productName = request.getParameter("productName");
        String productImage = request.getParameter("productImage");
        String brief = request.getParameter("brief");

        int typeId = Integer.parseInt(request.getParameter("typeId"));
        String unit = request.getParameter("unit");

        String priceStr = request.getParameter("price");
        BigDecimal price = BigDecimal.ZERO;

        if (priceStr != null && !priceStr.isEmpty()) {
            price = new BigDecimal(priceStr);
        }

        String discountStr = request.getParameter("discount");
        int discount = 0;

        if (discountStr != null && !discountStr.isEmpty()) {
            discount = Integer.parseInt(discountStr);
        }

        Accounts account = (Accounts) request.getSession().getAttribute("user");
        Categories category = new CategoryService().getCategoryById(typeId);

        Products p = productService.getProductById(productId);

        p.setProductName(productName);
        p.setProductImage(productImage);
        p.setBrief(brief);
        p.setTypeId(category);
        p.setAccount(account);
        p.setUnit(unit);
        p.setPrice(price);
        p.setDiscount(discount);

        productService.updateProduct(p);

        response.sendRedirect(request.getContextPath()
                + "/Main?service=product&action=list");
    }

    private void productDetail(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession();
        Accounts a = (Accounts) session.getAttribute("user");

        String product = request.getParameter("product");
        Products p = productService.getProductById(product);
        request.setAttribute("product", p);
        if (a != null) {
            // Cookkie
            Cookie[] cookies = request.getCookies();
            String viewd = "";
            if (cookies != null) {
                for (Cookie c : cookies) {
                    if (c.getName().equals("viewedProducts")) {
                        viewd = c.getValue();
                    }
                }
            }
            if (!viewd.contains(product)) {
                viewd = viewd + product + "-";
            }

            Cookie cookie = new Cookie("viewedProducts", viewd);
            cookie.setMaxAge(60);
            response.addCookie(cookie);

            viewProducts(request, response, viewd);
        }

        request.getRequestDispatcher(PRODUCT_DETAIL).forward(request, response);

    }

    private void productView(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<Products> list = productService.getAllProducts();
        List<Categories> listc = categoryService.getAllCategories();
        request.setAttribute("listc", listc);
        request.setAttribute("list", list);
        request.getRequestDispatcher(PRODUCT_LIST_CUST).forward(request, response);
    }

    private void productSearch(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String search = request.getParameter("search");
        List<Products> listSearch = productService.searchByName(search);
        List<Categories> listc = categoryService.getAllCategories();
        request.setAttribute("listc", listc);

        request.setAttribute("list", listSearch);
        request.getRequestDispatcher(PRODUCT_LIST_CUST).forward(request, response);
    }

    private void productCategory(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        int searchCate = 0;
        try {
            searchCate = Integer.parseInt(request.getParameter("searchCategory"));
        } catch (NumberFormatException e) {
            productView(request, response);
        }

        List<Products> listSearchCate = productService.findByCategory(searchCate);
        List<Categories> listc = categoryService.getAllCategories();
        request.setAttribute("listc", listc);
        request.setAttribute("list", listSearchCate);
        request.getRequestDispatcher(PRODUCT_LIST_CUST).forward(request, response);
    }

    private void productSortPrice(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String type = request.getParameter("type");

        List<Products> list;

        if ("asc".equals(type)) {

            list = productService.sortPriceAsc();

        } else if ("desc".equals(type)) {

            list = productService.sortPriceDesc();

        } else {

            list = productService.getAllProducts();
        }

        request.setAttribute("list", list);
        List<Categories> listc = categoryService.getAllCategories();
        request.setAttribute("listc", listc);

        request.getRequestDispatcher(PRODUCT_LIST_CUST).forward(request, response);
    }

    private void viewProducts(HttpServletRequest request, HttpServletResponse response, String viewed) {
//        Cookie[] cookies = request.getCookies();
//        String viewed = "";
//
//        if (cookies != null) {
//
//            for (Cookie c : cookies) {
//
//                if (c.getName().equals("viewedProducts")) {
//                    viewed = c.getValue();
//                }
//            }
//        }

        if (!viewed.isEmpty()) {

            String[] ids = viewed.split("-");

            List<Products> list = new ArrayList<>();

            for (String id : ids) {

                if (!id.isEmpty()) {

                    Products p = productService.getProductById(id);

                    list.add(p);
                }
            }

            request.setAttribute("viewedProducts", list);
        }
    }
}
