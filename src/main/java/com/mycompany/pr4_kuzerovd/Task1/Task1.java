package com.mycompany.pr4_kuzerovd.Task1;

public class Task1 {
    public static void main(String[] args) {
       
        MyThread thread1 = new MyThread("Поток 1");
        MyThread thread2 = new MyThread("Поток 2");
        MyThread thread3 = new MyThread("Поток 3");

        
        thread1.start();
        thread2.start();
        thread3.start();
    }
}


class MyThread extends Thread {
    private String name;

    public MyThread(String name) {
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