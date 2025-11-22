package com.collection;
import java.util.*;
public class HashSetDemo {

	public static void main(String[] args) {
		HashSet<Integer>numberSet=new HashSet();
		numberSet.add(10);//auto Boxing
		numberSet.add(3);

		numberSet.add(4);
		numberSet.add(5);
		numberSet.add(6);
		numberSet.add(9);
		numberSet.add(3);
		numberSet.add(25);
		numberSet.add(18);
		System.out.println(numberSet);
		for(Integer i:numberSet)
		{
			System.out.println(i);
		}
		Iterator <Integer> num=numberSet.iterator();
		while(num.hasNext()==true) {
			System.out.println("Using iterator"+num.next());
		}
	}
}
