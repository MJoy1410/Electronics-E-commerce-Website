/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package repository;

import entity.Orders;
import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.TypedQuery;
import utils.JPAUtil;

/**
 *
 * @author Trần Minh Tuấn
 */
public class OrderRepository implements Accessible<Orders> {

    @Override
    public void insertRec(Orders o) {
        EntityManager em = JPAUtil.getEntityManager();

        try {
            em.getTransaction().begin();

            em.persist(o);

            em.getTransaction().commit();
        } finally {
            em.close();
        }
    }

    @Override
    public void updateRec(Orders o) {
        EntityManager em = JPAUtil.getEntityManager();

        try {
            em.getTransaction().begin();

            em.merge(o);

            em.getTransaction().commit();
        } finally {
            em.close();
        }
    }

    @Override
    public void deleteRec(Object id) {
        EntityManager em = JPAUtil.getEntityManager();

        try {
            Orders o = em.find(Orders.class, id);

            if (o != null) {
                em.getTransaction().begin();

                em.remove(o);

                em.getTransaction().commit();
            }
        } finally {
            em.close();
        }
    }

    @Override
    public Orders getObjectById(Object id) {
        EntityManager em = JPAUtil.getEntityManager();

        try {
            return em.find(Orders.class, id);
        } finally {
            em.close();
        }
    }

    @Override
    public List<Orders> listAll() {
        EntityManager em = JPAUtil.getEntityManager();

        try {
            TypedQuery<Orders> query
                    = em.createQuery("SELECT o FROM Orders o", Orders.class);

            return query.getResultList();
        } finally {
            em.close();
        }
    }

    public List<Orders> findByAccount(String account) {

        EntityManager em = JPAUtil.getEntityManager();

        try {
            String jpql = "SELECT o FROM Orders o WHERE o.account.account = :acc";

            TypedQuery<Orders> query
                    = em.createQuery(jpql, Orders.class);

            query.setParameter("acc", account);

            return query.getResultList();

        } finally {
            em.close();
        }
    }

    public void create(Orders order) {
        insertRec(order);
    }

    public List<Orders> getOrdersByAccount(String account) {

        EntityManager em = JPAUtil.getEntityManager();

        TypedQuery<Orders> q = em.createQuery(
                "SELECT o FROM Orders o WHERE o.account.account = :acc ORDER BY o.orderDate DESC",
                Orders.class
        );

        q.setParameter("acc", account);

        List<Orders> list = q.getResultList();

        em.close();

        return list;

    }

    public List<Orders> getAllOrders() {

        EntityManager em = JPAUtil.getEntityManager();

        TypedQuery<Orders> q = em.createQuery(
                "SELECT o FROM Orders o ORDER BY o.orderDate DESC",
                Orders.class
        );

        List<Orders> list = q.getResultList();

        em.close();

        return list;
    }
    
    

}
