package com.librarybookmanagament.bookmanagement;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

public class BookDAO {







	    private SessionFactory sessionFactory;

	    public BookDAO() {
	        sessionFactory = Utility.getSessionFactory();
	    }

	    private Session getSession() {
	        return sessionFactory.openSession();
	    }
	    
	    // CREATE
	    public void save(Book p) {
	        Transaction tx = null;

	        try(Session session = getSession()) {

	            tx = session.beginTransaction();

	            session.persist(p);

	            tx.commit();

	            System.out.println("Book details saved");

	        } catch(Exception e) {

	            if(tx != null)
	                tx.rollback();

	            e.printStackTrace();
	        }
	    }

	    // READ ONE
	    public Book getBook(int id) {

	        try(Session session = getSession()) {
	            return session.get(Book.class, id);
	        }
	    }	

	    // READ ALL
	    public List<Book> getAllBooks() {

	        try(Session session = getSession()) {

	            return session.createQuery(
	                    "from Book", Book.class)
	                    .list();
	        }
	    }

	    // UPDATE
	    public void update(Book p) {

	        Transaction tx = null;

	        try(Session session = getSession()) {

	            tx = session.beginTransaction();

	            session.merge(p);

	            tx.commit();

	            System.out.println("Book details Updated");

	        } catch(Exception e) {

	            if(tx != null)
	                tx.rollback();

	            e.printStackTrace();
	        }
	    }

	    // DELETE
	    public void delete(int id) {

	        Transaction tx = null;

	        try(Session session = getSession()) {

	            tx = session.beginTransaction();

	            Book p = session.get(Book.class, id);

	            if(p != null) {
	                session.remove(p);
	            }

	            tx.commit();
	            
	            

	            System.out.println("Book data deleted");

	        } catch(Exception e) {

	            if(tx != null)
	                tx.rollback();

	            e.printStackTrace();
	        }
	    }
	}


