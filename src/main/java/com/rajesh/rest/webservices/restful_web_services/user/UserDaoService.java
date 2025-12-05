package com.rajesh.rest.webservices.restful_web_services.user;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

import org.springframework.stereotype.Component;



@Component
public class UserDaoService{
	//static array List
	private static List<User> users=new ArrayList<>();
	private static int count=0;
	static {
		users.add(new User(++count,"Rajesh",LocalDate.now().minusWeeks(89).minusYears(15)));
		users.add(new User(++count,"Venky",LocalDate.now().minusWeeks(64).minusYears(10)));
		users.add(new User(++count,"Siva",LocalDate.now().minusYears(18).minusYears(30)));
		users.add(new User(++count,"Subbu",LocalDate.now().minusYears(36).minusYears(25)));
	}
	
	public List<User> findAll(){
		return users;
	}
	
	public User findOne(int id){
		Predicate<? super User> predicate=user->user.getId()==id;
		return users.stream().filter(predicate).findFirst().orElse(null);
	}
	public void deleteById(int id){
		Predicate<? super User> predicate=user->user.getId()==id;
		users.removeIf(predicate);
	}
	public User save(User user) {
		user.setId(++count);
		users.add(user);
		return user;
	}
	
}
