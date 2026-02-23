package functional;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Products {
	int id;
	String name;
	int price;
	public Products(int id, String name, int price) {
		super();
		this.id = id;
		this.name = name;
		this.price = price;
	}
	@Override
	public String toString() {
		return "Products [id=" + id + ", name=" + name + ", price=" + price + "]";
	}
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getPrice() {
		return price;
	}
	public void setPrice(int price) {
		this.price = price;
	}
	public static void main(String[] args) {
		Products p1= new Products(11,"ponds",150);
		Products p2= new Products(12,"santoor",200);
		Products p3= new Products(14,"dove,",500);
		Products p4= new Products(16,"Lux",200);
		List<Products> list= Arrays.asList(p1,p2,p3,p4);
		list.stream().forEach(System.out::println);
		//Collections.sort(list,new BasedonId());
		Collections.sort (list, new Comparator<Products>() {

		  //  @Override
		    public int compare(Products o1, Products o2) {
		        return Integer.compare(o1.getId(), o2.getId());
		    }
		 
		});
		
		 
	}
	

}
