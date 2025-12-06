package com.ty;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;



public class SaveMobileSim {
	public static void main(String[]args) {
		  EntityManagerFactory entityManagerFactory=Persistence.createEntityManagerFactory("vikas");
	        EntityManager entityManager= entityManagerFactory.createEntityManager();
	        EntityTransaction  entityTransaction=entityManager.getTransaction();
	        Mobile mobile=new Mobile();
	        mobile.setBrand("Samsung");
	        mobile.setColor("Black");
	        mobile.setCost(20000.0);
	        mobile.setRam("10gb");
	        
	        Mobile mobile1=new Mobile();
	        mobile1.setBrand("pocco");
	        mobile1.setColor("grey");
	        mobile1.setCost(30000.0);
	        mobile1.setRam("20gb");
	        
	        Sim sim=new Sim();
	        sim.setCost(10);
	        sim.setType("4g");
	        sim.setPhno(345678910);
	        sim.setProvider("BSNL");

	        Sim sim1=new Sim();
	        sim1.setCost(60);
	        sim1.setType("4g");
	        sim1.setPhno(345678989);
	        sim1.setProvider("BSNL");

	        Sim sim2=new Sim();
	        sim2.setCost(20);
	        sim2.setType("4g");
	        sim2.setPhno(345678919);
	        sim2.setProvider("    Airtel");

	        Sim sim3=new Sim();
	        sim3.setCost(40);
	        sim3.setType("4g");
	        sim3.setPhno(345678918);
	        sim3.setProvider("idea");

	        List<Sim> list1=new ArrayList<Sim>();
	        list1.add(sim);
	        list1.add(sim1);

	        List list=(List) new ArrayList<Sim>();
	        list.add(sim2);
	        list.add(sim3);
	        
	        mobile.setSim(list);
	        mobile1.setSim(list1);
	        entityTransaction.begin();
	        entityManager.persist(mobile);
	        entityManager.persist(mobile1);
	        entityManager.persist(sim);
	        entityManager.persist(sim1);
	        entityManager.persist(sim2);
	        entityManager.persist(sim3);
	        entityTransaction.commit();
	            }

	        
	        }


