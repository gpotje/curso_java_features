package com.java8;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ExemploThread {

    private static final Logger logger = LoggerFactory.getLogger(ExemploThread.class);
    
    public static void main(String[] args) {

    logger.info("AQUI");
       
    Thread t1 = new Thread(new Runnable() {

        @Override
        public void run() {
             System.out.println("Thread 1 ");
        }
        
    });
    t1.start();

    Thread t2 = new Thread(() -> System.out.println("Thread 2 "));
        
    t2.start();
    }


}
