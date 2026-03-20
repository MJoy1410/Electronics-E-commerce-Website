/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package repository;

import entity.OrderDetails;
import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.TypedQuery;
import utils.JPAUtil;

/**
 *
 * @author Trần Minh Tuấn
 */
public class OrderDetailRepository implements Accessible<OrderDetails>{

    @Override
    public void insertRec(OrderDetails d) {
        EntityManager em = JPAUtil.getEntityManager();

        try {
            em.getTransaction().begin();

            em.persist(d);

            em.getTransaction().commit();
        } finally {
            em.close();
        }
    }

    @Override
    public void updateRec(OrderDetails d) {
        
        EntityManager em = JPAUtil.getEntityManager();

        try {
            em.getTransaction().begin();

            em.merge(d);

            em.getTransaction().commit();
        } finally {
            em.close();
        }
    }

    @Override
    public void deleteRec(Object id) {
        EntityManager em = JPAUtil.getEntityManager();

        try {

            OrderDetails detail = em.find(OrderDetails.class, id);

            if (detail != null) {

                em.getTransaction().begin();

                em.remove(detail);

                em.getTransaction().commit();
            }

        } finally {
            em.close();
        }
    }

    @Override
    public OrderDetails getObjectById(Object id) {
        EntityManager em = JPAUtil.getEntityManager();

        try {
            return em.find(OrderDetails.class, id);
        } finally {
            em.close();
        }
    }

    @Override
    public List<OrderDetails> listAll() {
        EntityManager em = JPAUtil.getEntityManager();

        try {
            TypedQuery<OrderDetails> query =
                    em.createQuery("SELECT d FROM OrderDetails d", OrderDetails.class);

            return query.getResultList();

        } finally {
            em.close();
        }
    }
    public List<OrderDetails> findByOrder(int orderId) {

        EntityManager em = JPAUtil.getEntityManager();

        try {

            String jpql =
                    "SELECT d FROM OrderDetails d WHERE d.orders.orderId = :id";

            TypedQuery<OrderDetails> query =
                    em.createQuery(jpql, OrderDetails.class);

            query.setParameter("id", orderId);

            return query.getResultList();

        } finally {
            em.close();
        }
    }

    public void create(OrderDetails detail) {
        insertRec(detail);
    }
    
}
