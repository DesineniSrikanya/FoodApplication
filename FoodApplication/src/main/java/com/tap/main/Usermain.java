package com.tap.main;

import java.util.List;
import java.util.Scanner;

import com.tap.DAOimplements.UserDAOimplements;
import com.tap.model.User;

public class Usermain {
	
	public static void main(String[] args) {
	    Scanner sc=new Scanner(System.in);
	    UserDAOimplements ud=new UserDAOimplements();
	    
	    //----Add-User//-----
	    System.out.println("Enter the userid");
	    int userid=sc.nextInt();
	    System.out.println("Enter the username");
	    String username=sc.next();
	    System.out.println("Enter the password");
	    String password=sc.next();
	   System.out.println("Enter the email");
	    String email=sc.next();
	    System.out.println("Enter the address");
	    String address=sc.next();
	    System.out.println("Enter the role");
	    String role=sc.next();
	    
	    User u=new User(userid, username,password,email,address,role);
	    ud.addUser(u);
	    System.out.println("Inserted");
	    
	    //----GET_USER-----///
	    
	   System.out.println("Enter user id");
	    int id=sc.nextInt();
	    User user1=ud.getUser(id);
	    System.out.println(user1);
	   
	    
	    //UPDATE_USER//
	    
	    System.out.println("Enter the userId");
	    int userid1=sc.nextInt();
	    System.out.println("Enter the email");
	    String email1=sc.next();
	     User user=ud.getUser(userid1);
	    user.setEmail(email1);
	    ud.updateUser(user);
	    System.out.println(user);
	    
	    //DELETE_USER//
	    
	    ud.deleteUser(3);
	    System.out.println("Deleted");
	    
	    //GET_ALL_USER//
	    

	    List<User> users = ud.getAllUser();
	    for (User u1 : users) {
	        System.out.println(u1);
	    }
	    sc.close();
	}


}
