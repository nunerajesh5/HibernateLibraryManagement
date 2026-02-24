package org.example;

import org.hibernate.Session;
import org.hibernate.Transaction;

public class MemberDAO {

    public void createUser(Member member){
        try (Session session = HibernateUtil.getSessionFactory().openSession()){

            String hql="FROM Member WHERE email= :email";
            Member existing=session.createQuery(hql,Member.class)
                    .setParameter("email", member.getEmail())
                    .uniqueResult();

            if(existing !=null){
                throw new RuntimeException("Member with email "+member.getEmail()+" already exists");
            }



            Transaction tx=session.beginTransaction();
            session.persist(member);
            tx.commit();
        }
    }}
