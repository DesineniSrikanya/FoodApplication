package com.tap.main;

import java.util.List;
import java.util.Scanner;

import com.tap.DAOimplements.MenuDAOimplements;
import com.tap.model.Menu;

public class MenuMain {
	
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		MenuDAOimplements md = new MenuDAOimplements();
		
		//ADD//

		System.out.println("Enter Restaurant ID:");
		int restaurantId = sc.nextInt();
		sc.nextLine();

		System.out.println("Enter Item Name:");
		String itemName = sc.nextLine();

		System.out.println("Enter Description:");
		String description = sc.nextLine();

		System.out.println("Enter Price:");
		double price = sc.nextDouble();

		System.out.println("Is Available (true/false):");
		boolean isAvailable = sc.nextBoolean();
		sc.nextLine();

		System.out.println("Enter Image Path:");
		String imagePath = sc.nextLine();

		Menu menu = new Menu(0, restaurantId, itemName, description, price, isAvailable, imagePath);
		md.addMenu(menu);

		System.out.println("Menu Inserted ");
		
		//GET//
		
		System.out.println("Enter Menu ID to fetch:");
		int menuId = sc.nextInt();
		Menu m = md.getMenu(menuId);
		System.out.println(m);
		
		//UPDATE//
		
		System.out.println("Enter Menu ID to update:");
		int menuUpdateId = sc.nextInt();
		sc.nextLine();

		Menu menuUpdate = md.getMenu(menuUpdateId);

		System.out.println("Enter new Restaurant ID:");
		menuUpdate.setRestaurantId(sc.nextInt());
		sc.nextLine();

		System.out.println("Enter new Item Name:");
		menuUpdate.setItemName(sc.nextLine());

		System.out.println("Enter new Description:");
		menuUpdate.setDescription(sc.nextLine());

		System.out.println("Enter new Price:");
		menuUpdate.setPrice(sc.nextDouble());

		System.out.println("Is Available (true/false):");
		menuUpdate.setAvailable(sc.nextBoolean());
		sc.nextLine();

		System.out.println("Enter new Image Path:");
		menuUpdate.setImagePath(sc.nextLine());

		md.updateMenu(menuUpdate);
		System.out.println("Menu Updated ");
		
		
		//DELETE//
		
		System.out.println("Enter Menu ID to delete:");
		int menuDeleteId = sc.nextInt();
		md.deleteMenu(menuDeleteId);
		System.out.println("Menu Deleted ");
		
		//GET_ALL//
		System.out.println("Enter Restaurant ID to fetch menus:");
		int restaurantId1 = sc.nextInt();
		
	    List<Menu> allMenusByRestaurant = md.getAllMenusByRestaurant(restaurantId1);
		for(Menu menuItem : allMenusByRestaurant) {
		    System.out.println(menuItem);
		}
      sc.close();
}

}
