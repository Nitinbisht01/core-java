package com.collection;
import java.util.*;
import java.util.Map.Entry;


public class HashMapDemo {

	public static void main(String[] args) {
		
		HashMap<String,Integer>playerMap=new HashMap<>();
		playerMap.put("Ms Dhoni", 7);//Entry
		playerMap.put("Kohli", 18);
		playerMap.put("KL Rahul", 1);
		playerMap.put("Rohit", 45);
		System.out.println(playerMap);
		
		System.out.println("____________________________Fetching Data From Hash Map______________________________________");
		//it will return the set of every entry
		for(Entry<String,Integer> e:playerMap.entrySet()) {
		String playerName=e.getKey();
		int jersyNumber=e.getValue();
		System.out.println(playerName+","+jersyNumber);
		
		}
	}
}
