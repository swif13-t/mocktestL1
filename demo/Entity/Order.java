package com.example.demo.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Order {
	@Id
	private int id;
	private String customername;
	private double amount;
	private String status;
	private String city;
	private int itemscount;
	public Order(int id, String customername,double amount,String status,String city,int itemscount) {
		 this.id=id;
		 this.customername=customername;
		 this.amount=amount;
		 this.status=status;
		 this.city=city;
		 this.itemscount=itemscount;
	}
	public int getId() {
		return id;
	}
	public void setId() {
		this.id=id;
	}
	public String getCustomername() {
		return customername;
	}
	public void setCustomername() {
		this.customername=customername;
	}
	public double GetAmount() {
		return amount;
	}
	public void setAmount() {
		this.amount=amount;
	}

}
