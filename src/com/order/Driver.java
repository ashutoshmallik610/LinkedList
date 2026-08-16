package com.order;

public class Driver {

	public static void main(String[] args) {


		OrderService orderService = new OrderService();
		
		OrderRepository orderRepository = new OrderRepository();
		
		orderRepository.getElements();
		
		orderService.addOrder();
		orderService.removeOrder();
		orderService.findOrder();
		
		orderService.displyOrders();

	}

}
