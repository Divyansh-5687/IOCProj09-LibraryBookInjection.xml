package com.nt.test;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.nt.library.Library;


public class MainClass {
    public static void main(String[] args) {
        // Load Spring context
    	 ApplicationContext ctx =
                 new ClassPathXmlApplicationContext("com/nt/cfgs/ApplicationContext.xml");

        // Get Library bean
    	 Library library = ctx.getBean("library", Library.class);

        // Display books
        library.displayBooks();
    }
}