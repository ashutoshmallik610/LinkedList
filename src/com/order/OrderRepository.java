package com.order;

import java.util.LinkedList;

public class OrderRepository 
{
	public LinkedList<Order> getElements()
	{
		LinkedList<Order> list = new LinkedList<Order>();
		
		list.add(new Order("HGFDSDF", "Rahul", 1233));
		list.add(new Order("UYTRED", "Pikun", 7567));
		list.add(new Order("FIUYFIK", "Divya", 9756));
		list.add(new Order("HGFDSDF", "Smruti", 8563));
		list.add(new Order("JUYTRD", "Rahul", 1975));
		list.add(new Order("JUYTRTF", "Chinu", 9438));
		
		return list;
	}
}
