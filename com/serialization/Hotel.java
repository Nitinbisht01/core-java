package com.serialization;

import java.io.Serializable;

public class Hotel implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
    public Hotel() {
		
		// TODO Auto-generated constructor stub
	}
    
    
	public Hotel(String name, String city, double rating) {
		
		this.name = name;
		this.city = city;
		this.rating = rating;
	}


	private String name,city;
	private double rating;
	private transient String todaysOffer;
	
	
	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}


	public String getCity() {
		return city;
	}


	public void setCity(String city) {
		this.city = city;
	}


	public double getRating() {
		return rating;
	}


	public void setRating(double rating) {
		this.rating = rating;
	}


	public String getTodaysOffer() {
		return todaysOffer;
	}


	public void setTodaysOffer(String todaysOffer) {
		this.todaysOffer = todaysOffer;
	}
	
	
}
