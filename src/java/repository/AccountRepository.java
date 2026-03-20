/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package repository;

import entity.Accounts;
import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.TypedQuery;
import utils.JPAUtil;

/**
 *
 * @author Trần Minh Tuấn
 */
public class AccountRepository implements Accessible<Accounts> {

    @Override
    public void insertRec(Accounts a) {
        EntityManager em = JPAUtil.getEntityManager();
        em.getTransaction().begin();
        em.persist(a);
        em.getTransaction().commit();
        em.close();
    }

    @Override
    public void updateRec(Accounts a) {
        EntityManager em = JPAUtil.getEntityManager();
        em.getTransaction().begin();
        em.merge(a);
        em.getTransaction().commit();
        em.close();
    }

    @Override
    public void deleteRec(Object id) {
        EntityManager em = JPAUtil.getEntityManager();

        Accounts a = em.find(Accounts.class, id);
        em.getTransaction().begin();
        em.remove(a);
        em.getTransaction().commit();

        em.close();
    }

    @Override
    public Accounts getObjectById(Object id) {
        EntityManager em = JPAUtil.getEntityManager();
        Accounts a = em.find(Accounts.class, id);

        em.close();
        return a;
    }

    @Override
    public List<Accounts> listAll() {
        EntityManager em = JPAUtil.getEntityManager();
        
        TypedQuery<Accounts> query = em.createQuery("Select a FROM Accounts a",Accounts.class);
        
        List<Accounts> list = query.getResultList();
        em.close();
        return list;
    }
    
    public Accounts login(String account, String pass){
        EntityManager em = JPAUtil.getEntityManager();
        
        String jpql = "Select a FROM Accounts a WHERE a.account=:u AND a.pass=:p";
        
        TypedQuery<Accounts> query = em.createQuery(jpql,Accounts.class);
        
        query.setParameter("u", account);
        query.setParameter("p", pass);
        
        Accounts a = query.getSingleResult();
        em.close();
        return a;
    }

}
