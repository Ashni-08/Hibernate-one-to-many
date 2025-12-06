package com.ty;


import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.ManyToOne;

@Entity
public class Sim {
	 @Id
	 @GeneratedValue(strategy = GenerationType.IDENTITY)
	 private int sid;
	 private String provider;
	 private String type;
	 private double cost;
	 private int phno;
	 public Sim(int sid, String provider, String type, double cost, int phno) {
		super();
		this.sid = sid;
		this.provider = provider;
		this.type = type;
		this.cost = cost;
		this.phno = phno;
	 }
	 public Sim() {
		super();
	 }
	 public int getSid() {
		 return sid;
	 }
	 public void setSid(int sid) {
		 this.sid = sid;
	 }
	 public String getProvider() {
		 return provider;
	 }
	 public void setProvider(String provider) {
		 this.provider = provider;
	 }
	 public String getType() {
		 return type;
	 }
	 public void setType(String type) {
		 this.type = type;
	 }
	 public double getCost() {
		 return cost;
	 }
	 public void setCost(double cost) {
		 this.cost = cost;
	 }
	 public int getPhno() {
		 return phno;
	 }
	 public void setPhno(int phno) {
		 this.phno = phno;
	 }
	 
	 
	

}
