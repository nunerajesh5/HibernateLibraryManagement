package org.example;

import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
//import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import java.time.LocalDateTime;
import java.util.List;
//import java.util.function.Predicate;

//import static org.example.HibernateUtil.sessionFactory;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
//        SessionFactory sessionFactory = new Configuration().configure().buildSessionFactory();

//        Session s = sessionFactory.openSession();
//
//        Transaction tx = s.beginTransaction();

//        s.persist(s1);
//        tx.commit();

//        s.close();



//        Session session = HibernateUtil.getSessionFactory().openSession();
//        CriteriaBuilder builder = session.getCriteriaBuilder();
//        CriteriaQuery<Object[]> criteriaQuery = builder.createQuery(Object[].class);
//        Root<Book> root = criteriaQuery.from(Book.class);
//
//        criteriaQuery.multiselect(root.get("id"), root.get("author"));
//
//        List<Object[]> result = session.createQuery(criteriaQuery).getResultList();
//
//        for(Object[] r:result){
//            System.out.println(r[0] +" "+r[1]);
//        }



//        CriteriaBuilder builder = session.getCriteriaBuilder();
//        CriteriaQuery<Object[]> criteriaQuery = builder.createQuery(Object[].class);
//        Root<Book> root = criteriaQuery.from(Book.class);
//
//        Predicate predicate = builder.and(
//                builder.greaterThan(root.get("id"), 0),
//                builder.equal(root.get("title"), "Harry Potter 2")
//        );
//
//        criteriaQuery.where(predicate);
//        List<Object[]> result = session.createQuery(criteriaQuery).getResultList();
//
//        for(Object[] a3: result){
//            System.out.println(a3[0]);
//        }


//        Criteria criteria = session.createCriteria(Book.class);
//
//        criteria.setProjection(Projections.rowCount());
//        Long count = (Long) criteria.uniqueResult();
//
//        session.close();
    }
}