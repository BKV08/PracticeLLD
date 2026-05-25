package com.springdemo.lld.practicelld.Threads;

public class HelloPrinter implements Runnable{


    public void run()
    {
        System.out.println("Hello World is printed by" + Thread.currentThread().getName());
    }


}
