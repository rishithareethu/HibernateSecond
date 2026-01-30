package com.kodnest.HibernateSecond;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;



/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
    	Scanner sc = new Scanner(System.in);
    	BankUser buser = new BankUser(sc.next(), sc.next(), sc.nextInt(), sc.nextInt(), sc.next(), sc.nextInt());
        
        //Step-1
        Configuration conf = new Configuration().configure("hibernate.cfg.xml");
        
        //Step-2
        SessionFactory factory = conf.buildSessionFactory();
        
        //Step-3
        Session session = factory.openSession();
        
        //Step-4
        Transaction transaction = session.beginTransaction();
        
        //Step-5
        session.persist(buser);
        
        //Step-6
        transaction.commit();
        
        //Step-7
        session.close();
        factory.close();
        sc.close();
    }
}
