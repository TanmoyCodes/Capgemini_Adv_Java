package com.lpu.day3;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class UpdateStudent {
	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");//create table
		EntityManager em = emf.createEntityManager();//crud
		EntityTransaction et = em.getTransaction();
		
		
	}
}
