package com.example.purge_users;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.example.dao.UsersDao;
import com.example.model.Users;

@SpringBootApplication
public class PurgeUsersApplication {
	
    @Autowired
    private UsersDao usersDao;
    
    public PurgeUsersApplication (UsersDao usersDao) {
		this.usersDao = usersDao;
		showUsers();
    }
    
    public void showUsers() {
    	try {
    		 Optional<Users> users= usersDao.findByUsername("test");
			 if (users.isPresent()) {
				 Users user= users.get();
				 System.out.println(user.getEmail());
			 }


		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
    	
    }
  
    
	public static void main(String[] args) {
		SpringApplication.run(PurgeUsersApplication.class, args);
        
	
	}
	

}
