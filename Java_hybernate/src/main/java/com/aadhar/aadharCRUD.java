package com.aadhar;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class aadharCRUD {
	public static void main(String[] args) {
	EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
	EntityManager em = emf.createEntityManager();
	EntityTransaction et = em.getTransaction();
	
	
	aadhar a = new aadhar();
	a.setId(101);
	a.setLocation("china");
	
	person p = new person();
	p.setId(10);
	p.setName("raju");
	p.setAdhar(a);
	
	et.begin();
	em.persist(p);
	em.persist(a);
	et.commit();
	}
}
