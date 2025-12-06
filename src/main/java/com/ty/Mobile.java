package com.ty;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToMany;

import java.util.List;

@Entity
public class Mobile {
	 @Id
	 @GeneratedValue(strategy = GenerationType.IDENTITY)
	 private int sid;
	 private String brand;
	 private String color;
	 private double cost;
	 private String ram;
	 @OneToMany
	 List<Sim> sim;
	 
	 public Mobile() {
		super();
	}
	 public Mobile(int sid, String brand, String color, double cost, String ram) {
			super();
			this.sid = sid;
			this.brand = brand;
			this.color = color;
			this.cost = cost;
			this.ram = ram;
		 }
	 public int getSid() {
		return sid;
	}
	 public void setSid(int sid) {
		 this.sid = sid;
	 }
	 public String getBrand() {
		 return brand;
	 }
	 public void setBrand(String brand) {
		 this.brand = brand;
	 }
	 public String getColor() {
		 return color;
	 }
	 public void setColor(String color) {
		 this.color = color;
	 }
	 public double getCost() {
		 return cost;
	 }
	 public void setCost(double cost) {
		 this.cost = cost;
	 }
	 public String getRam() {
		 return ram;
	 }
	 public void setRam(String ram) {
		 this.ram = ram;
	 }
	 public List<Sim> getSim() {
		 return sim;
	 }
	 public void setSim(List<Sim> sim) {
		 this.sim = sim;
	 }
}
	