package com.lpu.day3;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class saveStudent {
	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
		
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction(); 
		
		Student s = new Student();
		s.setStudentId(20);
		s.setName("xyzz");
		s.setPhone(44);
		
		et.begin();
		em.persist(s);
		
		et.commit();
	}
}
