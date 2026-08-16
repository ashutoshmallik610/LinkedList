package com.order;

public class Order {
	
	private String id;
	private String custName;
	private int amount;
	
	public Order(String id, String custName, int amount) 
	{
		this.id = id;
		this.custName = custName;
		this.amount = amount;
	}

	public String getId() {
		return id;
	}

	public String getCustName() {
		return custName;
	}

	public int getAmount() {
		return amount;
	}
	
	public void display()
	{
		System.out.println("Id - "+getId()+"Customer name - "+getId()+"Amount - "+getAmount());
	}

	@Override
	public String toString() {
		return "Order [id=" + id + ", custName=" + custName + ", amount=" + amount + "]\n";
	}
	
}
