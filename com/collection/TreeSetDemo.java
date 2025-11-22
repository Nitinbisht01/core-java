package com.collection;
import java.util.*;
public class TreeSetDemo {

	public static void main(String[] args) {
		TreeSet<Integer>numberSet=new TreeSet<>();//creating A container to store unique integer
		
		numberSet.add(10);//auto Boxing
		numberSet.add(3);

		numberSet.add(4);
		numberSet.add(5);
		numberSet.add(6);
		numberSet.add(9);
		numberSet.add(3);
		System.out.println(numberSet);
		for(Integer i:numberSet) {
			System.out.println(i);
		}
	}
}
