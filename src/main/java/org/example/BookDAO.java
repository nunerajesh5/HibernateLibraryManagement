package org.example;

import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class BookDAO {

    public void createBook(Book book){
        try(Session session = HibernateUtil.getSessionFactory().openSession()){

            String hql="FROM Book WHERE title= :title";
            Book existingBook=session.createQuery(hql, Book.class)
                    .setParameter("title", book.getTitle())
                    .uniqueResult();
            if(existingBook!=null){
                throw new RuntimeException("Book with title " + book.getTitle() + " already Exists");
            }

            Transaction tx = session.beginTransaction();
            session.persist(book);
            tx.commit();
        }
    }

    public List<Book> getBooksOfAuthor(String author){
        try(Session session= HibernateUtil.getSessionFactory().openSession()){
            return    session.createNamedQuery("Book.getBooksOfAuthor", Book.class)
                    .setParameter("authorName",author)
                    .list();
        }
    }

    public void findById(int id){
        try(Session session =  HibernateUtil.getSessionFactory().openSession()) {
            Book firstTime = session.find(Book.class, id);
            System.out.println("FirstTime " + firstTime);
        }

    }
    public void another(int id){
        try(Session session =  HibernateUtil.getSessionFactory().openSession()){


            Book secondTime=session.find(Book.class, id);
            System.out.println("secondTime "+secondTime);
        }
    }

    public void updateBook(Book book) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = session.beginTransaction();
            session.merge(book);
            tx.commit();
        }
    }

    public void deleteBook(int id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = session.beginTransaction();
            Book book = session.find(Book.class, id);
            if (book == null) {
                throw new ResourceNotFound("Book with id " + id + " is not found.");
            }
            session.remove(book);
            tx.commit();
        }
    }
}
