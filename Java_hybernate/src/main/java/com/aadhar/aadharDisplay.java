package com.aadhar;

import jakarta.persistence.EntityManagerFactory;

public class aadharDisplay {
	public static void main(String[] args) {
		EntityManagerFactory emp = Persistrnce.createEntirymanagerFactory("dev");
		EntityManager em = emp.createEntityManager();
		
	}
}
