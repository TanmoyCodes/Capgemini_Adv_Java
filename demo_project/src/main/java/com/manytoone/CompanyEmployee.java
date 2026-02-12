package com.manytoone;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class CompanyEmployee {
	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		
		Company company = new Company(101, "CG", "Bangalore");
		Employee emp1 = new Employee(10, "anjan", 30.00, company);
		Employee emp2 = new Employee(20,"name", 40.00, company);
	}
}
