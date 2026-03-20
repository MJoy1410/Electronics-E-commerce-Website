/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package repository;

import entity.Products;
import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.TypedQuery;
import utils.JPAUtil;

/**
 *
 * @author Trần Minh Tuấn
 */
public class ProductRepository implements Accessible<Products> {

    @Override
    public void insertRec(Products p) {
        EntityManager em = JPAUtil.getEntityManager();
        em.getTransaction().begin();

        em.persist(p);

        em.getTransaction().commit();

        em.close();
    }

    @Override
    public void updateRec(Products p) {
        EntityManager em = JPAUtil.getEntityManager();

        em.getTransaction().begin();

        em.merge(p);

        em.getTransaction().commit();
        em.close();

    }

    @Override
    public void deleteRec(Object id) {
        EntityManager em = JPAUtil.getEntityManager();
        Products p = em.find(Products.class, id);

        em.getTransaction().begin();
        em.remove(p);
        em.getTransaction().commit();
        em.close();

    }

    @Override
    public Products getObjectById(Object id) {
        EntityManager em = JPAUtil.getEntityManager();

        Products p = em.find(Products.class, id);
        em.close();
        return p;
    }

    @Override
    public List<Products> listAll() {
        EntityManager em = JPAUtil.getEntityManager();

        TypedQuery<Products> query = em.createQuery("Select p FROM Products p", Products.class);

        List<Products> list = query.getResultList();

        em.close();

        return list;
    }

    public List<Products> searchByName(String keyword) {

        EntityManager em = JPAUtil.getEntityManager();

        TypedQuery<Products> q = em.createQuery(
                "SELECT p FROM Products p WHERE LOWER(p.productName) LIKE :kw",
                Products.class
        );

        q.setParameter("kw", "%" + keyword.toLowerCase() + "%");

        List<Products> list = q.getResultList();

        em.close();

        return list;
    }

    public List<Products> findByCategory(int typeId) {

        EntityManager em = JPAUtil.getEntityManager();

        TypedQuery<Products> q = em.createQuery(
                "SELECT p FROM Products p WHERE p.typeId.typeId = :id",
                Products.class
        );

        q.setParameter("id", typeId);

        List<Products> list = q.getResultList();

        em.close();

        return list;
    }

    public List<Products> sortPriceAsc() {

        EntityManager em = JPAUtil.getEntityManager();

        TypedQuery<Products> q = em.createQuery(
                "SELECT p FROM Products p ORDER BY p.price ASC",
                Products.class
        );

        List<Products> list = q.getResultList();

        em.close();

        return list;
    }

    public List<Products> sortPriceDesc() {

        EntityManager em = JPAUtil.getEntityManager();

        TypedQuery<Products> q = em.createQuery(
                "SELECT p FROM Products p ORDER BY p.price DESC",
                Products.class
        );

        List<Products> list = q.getResultList();

        em.close();

        return list;
    }

}
