package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.MutationQuery;

public class ClientDemo {
    public static void main(String[] args) {
        
        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");
        
        SessionFactory sf = cfg.buildSessionFactory();
        
      
        insertTicket(sf);
       
        updateTicket(sf, 1, "Updated Name", "Confirmed");
        
        sf.close();
    }

    public static void insertTicket(SessionFactory sf) {
        Session session = sf.openSession();
        Transaction transaction = session.beginTransaction();
        
        try {
            Ticket ticket = new Ticket();
            ticket.setName("John Doe");
            ticket.setDate("2024-05-15");
            ticket.setStatus("Pending");
            
            session.persist(ticket);
            transaction.commit();
            System.out.println("Insert Operation: Ticket inserted successfully!");
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        } finally {
            session.close();
        }
    }

    public static void updateTicket(SessionFactory sf, int id, String newName, String newStatus) {
        Session session = sf.openSession();
        Transaction transaction = session.beginTransaction();
        
        try {
          
            String hql = "UPDATE Ticket SET name = ?1, status = ?2 WHERE id = ?3";
            
            MutationQuery query = session.createMutationQuery(hql);
            query.setParameter(1, newName);
            query.setParameter(2, newStatus);
            query.setParameter(3, id);
            
            int result = query.executeUpdate();
            transaction.commit();
            
            if (result > 0) {
                System.out.println("Update Operation: Ticket with ID " + id + " updated successfully!");
            } else {
                System.out.println("Update Operation: No ticket found with ID " + id);
            }
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        } finally {
            session.close();
        }
    }
}
