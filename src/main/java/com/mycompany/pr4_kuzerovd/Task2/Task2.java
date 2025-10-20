package com.mycompany.pr4_kuzerovd.Task2;

public class Task2 {
    public static void main(String[] args) {
        
        Thread thread1 = new Thread(new MyRunnable("Поток 1"));
        Thread thread2 = new Thread(new MyRunnable("Поток 2"));
        Thread thread3 = new Thread(new MyRunnable("Поток 3"));

        
        thread1.start();
        thread2.start();
        thread3.start();
    }
}


class MyRunnable implements Runnable {
    private String name;

    public MyRunnable(String name) {
        this.name = name;
    }

    @Override
    public void run() {
        for (int i = 0; i < 5; i++) {
            System.out.println(name + ": " + i);
            try {
                Thread.sleep(500); 
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}