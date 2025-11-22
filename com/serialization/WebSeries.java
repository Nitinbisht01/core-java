package com.serialization;

import java.io.*;



public class WebSeries implements Serializable 
{
	
		private static final long  serialVersionUID=1l;
		private String title;
		private String genre;
		private int seasons;
		private double rating;
		private boolean isOngoing;
		
	public WebSeries() {
			System.out.println("in Default constrouctor");
		}
	
	
	
	
	public WebSeries(String title, String genre, int seasons, double rating, boolean isOngoing) {
		System.out.println("in parametrised constructor");
		this.title = title;
		this.genre = genre;
		this.seasons = seasons;
		this.rating = rating;
		this.isOngoing = isOngoing;
	}



     public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public String getGenre() {
		return genre;
	}
	public void setGenre(String genre) {
		this.genre = genre;
	}
	public int getSeasons() {
		return seasons;
	}
	public void setSeasons(int seasons) {
		this.seasons = seasons;
	}
	public double getRating() {
		return rating;
	}
	public void setRating(double rating) {
		this.rating = rating;
	}
	public boolean isOngoing() {
		return isOngoing;
	}
	public void setOngoing(boolean isOngoing) {
		this.isOngoing = isOngoing;
	}


	
	
	
	

	

	
	
}
