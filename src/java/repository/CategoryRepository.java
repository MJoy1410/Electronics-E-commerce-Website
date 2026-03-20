/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package repository;

import entity.Categories;
import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.TypedQuery;
import utils.JPAUtil;

/**
 *
 * @author Trần Minh Tuấn
 */
public class CategoryRepository implements Accessible<Categories> {

    @Override
    public void insertRec(Categories c) {
        EntityManager em = JPAUtil.getEntityManager();
        em.getTransaction().begin();
        em.persist(c);
        em.getTransaction().commit();

        em.close();
    }

    @Override
    public void updateRec(Categories c) {
        EntityManager em = JPAUtil.getEntityManager();
        em.getTransaction().begin();
        em.merge(c);
        em.getTransaction().commit();

        em.close();
    }

    @Override
    public void deleteRec(Object id) {
        EntityManager em = JPAUtil.getEntityManager();

        Categories c = em.find(Categories.class, id);
        em.getTransaction().begin();
        em.remove(c);
        em.getTransaction().commit();

        em.close();
    }

    @Override
    public Categories getObjectById(Object id) {
        EntityManager em = JPAUtil.getEntityManager();
        Categories c = em.find(Categories.class, id);

        em.close();
        return c;
    }

    @Override
    public List<Categories> listAll() {
        EntityManager em = JPAUtil.getEntityManager();
        
        TypedQuery<Categories> query = em.createQuery("Select p FROM Categories p",Categories.class);
        
        List<Categories> list = query.getResultList();
        
        em.close();
        
        return list;
    }

}
