package com.fitness.activityservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ActivityserviceApplication {

	public static void main(String[] args) {

		try{SpringApplication.run(ActivityserviceApplication.class, args);}
		catch(RuntimeException e){
			e.printStackTrace();
		}
	}
}
