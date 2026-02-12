package com.lpu;

import java.util.Arrays;
import jakarta.persistence.*;

public class StudentDriver {

    public static void main(String[] args) {

        EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
        EntityManager em = emf.createEntityManager();
        EntityTransaction et = em.getTransaction();

        Student s1 = new Student();
        s1.setName("Raju");

        Student s2 = new Student();
        s2.setName("Ramu");

        Course c1 = new Course();
        c1.setTitle("Java");

        Course c2 = new Course();
        c2.setTitle("Spring");

        Trainer t1 = new Trainer();
        t1.setName("Amit");

        Trainer t2 = new Trainer();
        t2.setName("Rahul");

        // Student ↔ Course
        s1.setCourses(Arrays.asList(c1, c2));
        s2.setCourses(Arrays.asList(c1));

        // Course ↔ Trainer
        c1.setTrainers(Arrays.asList(t1));
        c2.setTrainers(Arrays.asList(t1, t2));

        et.begin();

        em.persist(t1);
        em.persist(t2);
        em.persist(c1);
        em.persist(c2);
        em.persist(s1);
        em.persist(s2);

        et.commit();

        em.close();
        emf.close();
    }
}
