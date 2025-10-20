package com.mycompany.pr4_kuzerovd.Task3;

import java.util.Scanner;

public class Task3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите задержку для первого потока (в миллисекундах): ");
        int delay1 = scanner.nextInt();

        System.out.print("Введите задержку для второго потока (в миллисекундах): ");
        int delay2 = scanner.nextInt();

        System.out.print("Введите задержку для третьего потока (в миллисекундах): ");
        int delay3 = scanner.nextInt();

        
        Thread thread1 = new MyThreadWithDelay("Поток 1", delay1);
        Thread thread2 = new MyThreadWithDelay("Поток 2", delay2);
        Thread thread3 = new MyThreadWithDelay("Поток 3", delay3);

        
        thread1.start();
        thread2.start();
        thread3.start();

        try {
            
            thread1.join();
            thread2.join();
            thread3.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("Все потоки завершили выполнение.");
    }
}


class MyThreadWithDelay extends Thread {
    private String name;
    private int delay;

    public MyThreadWithDelay(String name, int delay) {
        this.name = name;
        this.delay = delay;
    }

    @Override
    public void run() {
        for (int i = 0; i < 5; i++) {
            System.out.println(name + ": " + i);
            try {
                Thread.sleep(delay); 
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}