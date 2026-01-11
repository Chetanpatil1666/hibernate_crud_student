//
//package com.main;
//
//import org.hibernate.Session;
//import org.hibernate.SessionFactory;
//import org.hibernate.Transaction;
//import org.hibernate.cfg.Configuration;
//import org.hibernate.query.MutationQuery;
//
//import com.entity.Student;
//
//public class InsertData {
//
//	public static void main(String[] args) {
//
//		Configuration cfg = new Configuration();
//		cfg.configure("hibernate.cfg.xml");
//		cfg.addAnnotatedClass(Student.class);
//
//		SessionFactory sf = cfg.buildSessionFactory();
//		Session ss = sf.openSession();
//		Transaction tr = ss.beginTransaction();
//
//		String sqlQuery = "INSERT INTO Studinfo (age, address, name, surname) VALUES (:age, :address, :name, :surname)";
//		MutationQuery query = ss.createNativeMutationQuery(sqlQuery);
//		query.setParameter("age", 21);
//		query.setParameter("address", "Tapi");
//		query.setParameter("name", "Nikhil");
//		query.setParameter("surname", "Prajapati");
//		query.executeUpdate();
//
//
//		System.out.println("Data is inserted...");
//		tr.commit();
//		ss.close();
//	}
//
//}
