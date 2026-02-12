package com.aadhar;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class aadharUpdate {
	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		
		person p = em.find(person.class, 10);
		p.setName("raju xyz");
		aadhar a = p.getAdhar();
		a.setLocation("India");
		et.begin();
		em.merge(p);
		em.merge(a);
		et.commit();
	}
}
