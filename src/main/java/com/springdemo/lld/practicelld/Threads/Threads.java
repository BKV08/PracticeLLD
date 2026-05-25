package com.springdemo.lld.practicelld.Threads;

public class Threads {

    public static void main(String[] args)
    {

        System.out.println(Thread.currentThread().getName());
        System.out.println(Thread.currentThread().getName());
        HelloPrinter hlp = new HelloPrinter();

        Thread t1 = new Thread(hlp);
        t1.start();
        Thread t2 = new Thread(hlp);
        t2.start();
        Thread t3  = new Thread(hlp);
        t3.start();
        Thread t4  = new Thread();
          t4.start();


        System.out.println("Hello World printed" + Thread.currentThread().getName());
        System.out.println("Hello World printed" + Thread.currentThread().getName());
        System.out.println("Hello World printed " + Thread.currentThread().getName());
        System.out.println("Hello World printed" + Thread.currentThread().getName());
        System.out.println("Hello World printed" + Thread.currentThread().getName());
        System.out.println("Hello World printed" + Thread.currentThread().getName());
        System.out.println("Hello World printed" + Thread.currentThread().getName());


    }

}
