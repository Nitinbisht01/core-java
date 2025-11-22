package com.collection;
import java.util.*;
public class ProductDemo {
	
	private ArrayList<Product>productList;
	
	public ProductDemo() 
	{
		productList=new ArrayList<Product>();
		
	}
	
	public void addproduct()
	{
		Product p=new Product("Nvidia RTX 3050", 30000f, "Electronics");
		productList.add(p);
		Product p2=new Product("Smart Watch",10000f,"Electronics");
		productList.add(p2);
	}
	public void viewProduct() {
		for(Product x:productList)
		{
			String name=x.getName();
			String cat=x.getCategory();
			float pr=x.getPrice();
			System.out.println(name+" has Price "+pr+" the category is "+cat);
		}
	}

	public static void main(String[] args) {
		ProductDemo pd=new ProductDemo();
		pd.addproduct();
		pd.viewProduct();
	}
}
