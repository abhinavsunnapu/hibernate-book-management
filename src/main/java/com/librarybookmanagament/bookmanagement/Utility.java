package com.librarybookmanagament.bookmanagement;



	import org.hibernate.SessionFactory;
	import org.hibernate.cfg.Configuration;

	public class Utility {

	    private static SessionFactory sessionFactory;

	    static {
	        try {

	            System.out.println("Loading Hibernate...");

	            sessionFactory = new Configuration()
	                    .configure("hibernate.cfg.xml")
	                    .buildSessionFactory();

	            System.out.println("SessionFactory Created");

	        } catch (Exception e) {

	            System.out.println("Hibernate Error:");
	            e.printStackTrace();

	            throw new RuntimeException(e);
	        }
	    }

	    public static SessionFactory getSessionFactory() {
	        return sessionFactory;
	    }
	}

