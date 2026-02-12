package com.lpu;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class AdharPersonDriver {
	public static void main(String[] args) {
		
		
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
		EntityManager em = emf.createEntityManager()	;
		EntityTransaction et = em.getTransaction();
		
		Person person = new Person();
		person.setId(10);
		person.setName("ramu");
		
		Adhar adhar = new Adhar();
		adhar.setId(101);
		adhar.setLocation("India");
		
		person.setAdhar(adhar);
		adhar.setPerson(person);
		
		et.begin();
		em.persist(adhar);
		em.persist(person);
		et.commit();
	}
}
