package com.order;

import java.util.LinkedList;

public class OrderService 
{
	OrderRepository orderRepository = new OrderRepository();
	
	LinkedList<Order> orders = orderRepository.getElements();
	
	public void addOrder()
	{
		orders.add(new Order("DFGHJHGF", "Sandep", 7654));
		System.out.println("Order Added : ");
		System.out.println(orders);
	}
	public void removeOrder()
	{
		orders.remove(1);
		
		System.out.println("Order Removed : ");
		System.out.println(orders);
	}
	public void findOrder()
	{
		for(Order r : orders)
		{
			if(r.getId().equals("FIUYFIK"))
			{
				r.display();
			}
		}
	}
	public void displyOrders()
	{
		for(Order or : orders)
		{
			or.display();
		}
	}
}
