/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service;

import entity.Products;
import java.util.List;
import java.util.Set;
import javax.persistence.EntityManager;
import javax.persistence.TypedQuery;
import repository.ProductRepository;
import utils.JPAUtil;

/**
 *
 * @author Trần Minh Tuấn
 */
public class ProductService {

    private ProductRepository repo;

    public ProductService() {
        repo = new ProductRepository();
    }

    public List<Products> getAllProducts() {
        return repo.listAll();
    }

    public Products getProductById(String id) {
        return repo.getObjectById(id);
    }

    public void createProduct(Products p) {
        repo.insertRec(p);
    }

    public void updateProduct(Products p) {
        repo.updateRec(p);
    }

    public void deleteProduct(String id) {
        repo.deleteRec(id);
    }

    public List<Products> getProductsByIds(Set<String> ids) {
        EntityManager em = JPAUtil.getEntityManager();

        TypedQuery<Products> q = em.createQuery(
                "SELECT p FROM Products p WHERE p.productId IN :ids",
                Products.class
        );

        q.setParameter("ids", ids);

        List<Products> list = q.getResultList();

        em.close();

        return list;
    }

    public List<Products> searchByName(String key) {
        return repo.searchByName(key);
    }

    public List<Products> findByCategory(int typeId) {
        return repo.findByCategory(typeId);
    }

    public List<Products> sortPriceAsc() {
        return repo.sortPriceAsc();
    }

    public List<Products> sortPriceDesc() {
        return repo.sortPriceDesc();
    }
}
