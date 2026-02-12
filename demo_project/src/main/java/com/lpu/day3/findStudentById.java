package com.lpu.day3;

import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class findStudentById {
	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
		
	}
}