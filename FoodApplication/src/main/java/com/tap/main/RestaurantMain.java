package com.tap.main;

import java.util.List;
import java.util.Scanner;

import com.tap.DAOimplements.RestaurantDAOimplements;
import com.tap.model.Restaurant;

public class RestaurantMain {
	
	
public static void main(String[] args) {
		
		Scanner sc =new Scanner(System.in);
		RestaurantDAOimplements rd = new RestaurantDAOimplements();
		
		//Add//
		
		Restaurant r = null;
		
		System.out.println("Enter the Restaurant Name");
		String name = sc.nextLine();

		System.out.println("Enter the Cuisine Type");
		String cuisineType = sc.nextLine();

		System.out.println("Enter the Delivery Time");
		String deliveryTime = sc.nextLine();

		System.out.println("Enter the Address");
		String address = sc.nextLine();

		System.out.println("Enter the Admin User ID");
		int adminUserId = sc.nextInt();

		System.out.println("Enter the Rating");
		double rating = sc.nextDouble();

		System.out.println("Is Restaurant Active (true/false)");
		boolean isActive = sc.nextBoolean();

		sc.nextLine(); 

		System.out.println("Enter the Image Path");
		String imagePath = sc.nextLine();

		 r = new Restaurant(0, name,cuisineType,deliveryTime,address,adminUserId,rating,isActive,imagePath);
		 rd.addRestaurant(r);

		System.out.println("Restaurant Inserted ");
		
		//GET//
		
        System.out.println("Enter the Restaurant ID to fetch:");
        int id = sc.nextInt(); 
        Restaurant restaurant = rd.getRestaurant(id);
        System.out.println(restaurant);
		
		//UPDATE//
		
		System.out.println("Enter the Restaurant ID to update:");
		int id1 = sc.nextInt();
		sc.nextLine();

		Restaurant restaurant1 = rd.getRestaurant(id1);

		System.out.println("Enter new Restaurant Name:");
		restaurant1.setName(sc.nextLine());

		System.out.println("Enter new Cuisine Type:");
		restaurant1.setCuisineType(sc.nextLine());

		System.out.println("Enter new Delivery Time:");
		restaurant1.setDeliveryTime(sc.nextLine());

		System.out.println("Enter new Address:");
		restaurant1.setAddress(sc.nextLine());

		System.out.println("Enter new Admin User ID:");
		restaurant1.setAdminUserId(sc.nextInt());

		System.out.println("Enter new Rating:");
		restaurant1.setRating(sc.nextDouble());

		System.out.println("Is Restaurant Active (true/false):");
		restaurant1.setActive(sc.nextBoolean());

		sc.nextLine(); 
		System.out.println("Enter new Image Path:");
		restaurant1.setImagePath(sc.nextLine());

		rd.updateRestaurant(restaurant1);

		System.out.println("Restaurant Updated ");
		
		//DELETE//
		
        System.out.println("Enter the Restaurant ID to delete:");
        int id2 = sc.nextInt();
        rd.deleteRestaurant(id2);
        System.out.println("Restaurant Deleted");
		
		//GET_ALL//
		
		RestaurantDAOimplements rd1 = new RestaurantDAOimplements();
		List<Restaurant> restaurants = rd1.getAllRestaurants();
		for (Restaurant r1 : restaurants) {
		    System.out.println(r1);
		}
		sc.close();
	}

}
