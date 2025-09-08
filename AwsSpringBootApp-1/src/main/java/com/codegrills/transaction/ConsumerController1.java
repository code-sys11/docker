package com.codegrills.transaction;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.annotation.PostConstruct;

@RequestMapping("/consumer")
@RestController
public class ConsumerController1 {

	List<User> userList=new ArrayList<User>();
	
@PostConstruct
public List<User>  userList(){
	System.out.println("list added ");
	

	
	
	
	User user=new User(1000,"nitish");
	User user1=new User(10001,"nitish1");
	User user2=new User(10002,"nitish2");
	User user3=new User(10003,"nitish3");
	User user4=new User(10004,"nitish4");
	userList.add(user);
	userList.add(user1);
	userList.add(user2);
	userList.add(user3);
	userList.add(user4);
	System.out.println(userList);
	
	return userList;
	
}
	
	
	
	
	
@RequestMapping("/user")
public 	 List<User> getUsers() {
		
	System.out.println("in getUsers api -consumer");
		
		return userList;
		
		
	}
	
}
