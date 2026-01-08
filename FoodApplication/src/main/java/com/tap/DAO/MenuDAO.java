package com.tap.DAO;

import java.util.List;

import com.tap.model.Menu;

public interface MenuDAO {
	
	 void addMenu(Menu m);
	    Menu getMenu(int id);
	    void updateMenu(Menu m);
	    void deleteMenu(int id);
	    List<Menu> getAllMenusByRestaurant(int restaurantId);

}
