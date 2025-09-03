package com.telusko.app;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class SpringBootdemoApplication {

	public static void main(String[] args) {
		//SpringApplication.run(SpringBootdemoApplication.class, args);

        ApplicationContext context = SpringApplication.run(SpringBootdemoApplication.class,args);
//        Alien obj = new Alien();
//        obj.code();

        //spring will create
//        Alien obj = context.getBean(Alien.class);
//        obj.code();
        //System.out.println("Hello world");

        Laptop lap  = context.getBean(Laptop.class);
        lap.compile();
	}

}
