package com.klef.fsad.exam;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;

@SpringBootApplication
public class ClientDemo implements CommandLineRunner
{

    @PersistenceContext
    private EntityManager em;

    public static void main(String[] args)
    {
        SpringApplication.run(ClientDemo.class,args);
    }

    @Override
    @Transactional
    public void run(String... args)
    {
        // INSERT RECORD
        Service s = new Service();
        s.setName("Network Setup");
        s.setDate("2026-03-10");
        s.setStatus("Pending");

        em.persist(s);

        // HQL UPDATE
        em.createQuery("update Service set name=:name, status=:status where id=:id")
                .setParameter("name","Server Maintenance")
                .setParameter("status","Completed")
                .setParameter("id",1)
                .executeUpdate();

        System.out.println("Record Inserted and Updated");
    }
}