package de.tum.in.ase.eist;

import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        System.out.println("Application started");
        detectDeadlock(new SwimmingPool());
        System.out.println("Application ended");
    }

    public static void detectDeadlock(SwimmingPool swimmingPool) {
        // TODO 2
        // create multiple threads 2 scenarios -> taking inspo from Basics

        //create 2 threads, half of which order 1, other half order 2

        List<Thread> threads= new ArrayList<>();

        Swimmer swimmer1 = new Swimmer();
        Swimmer swimmer2 = new Swimmer();
        Swimmer swimmer3 = new Swimmer();
        Swimmer swimmer4 = new Swimmer();
        Swimmer swimmer5 = new Swimmer();
        Swimmer swimmer6 = new Swimmer();
        Swimmer swimmer7 = new Swimmer();
        Swimmer swimmer8 = new Swimmer();
        Swimmer swimmer9 = new Swimmer();
        Swimmer swimmer10 = new Swimmer();



        threads = List.of(
                new Thread(() ->swimmer1.goToSwimmingPool(swimmingPool,SwimmingPoolActionOrder.LOCKER_BEFORE_CHANGING_ROOM)),
                new Thread(() ->swimmer2.goToSwimmingPool(swimmingPool,SwimmingPoolActionOrder.LOCKER_BEFORE_CHANGING_ROOM)),
                new Thread(() ->swimmer3.goToSwimmingPool(swimmingPool,SwimmingPoolActionOrder.LOCKER_BEFORE_CHANGING_ROOM)),
                new Thread(() ->swimmer4.goToSwimmingPool(swimmingPool,SwimmingPoolActionOrder.LOCKER_BEFORE_CHANGING_ROOM)),
                new Thread(() ->swimmer5.goToSwimmingPool(swimmingPool,SwimmingPoolActionOrder.LOCKER_BEFORE_CHANGING_ROOM)),

                new Thread(() -> swimmer6.goToSwimmingPool(swimmingPool,SwimmingPoolActionOrder.CHANGING_ROOM_BEFORE_LOCKER)),
                new Thread(() -> swimmer7.goToSwimmingPool(swimmingPool,SwimmingPoolActionOrder.CHANGING_ROOM_BEFORE_LOCKER)),
                new Thread(() -> swimmer8.goToSwimmingPool(swimmingPool,SwimmingPoolActionOrder.CHANGING_ROOM_BEFORE_LOCKER)),
                new Thread(() -> swimmer9.goToSwimmingPool(swimmingPool,SwimmingPoolActionOrder.CHANGING_ROOM_BEFORE_LOCKER)),
                new Thread(() -> swimmer10.goToSwimmingPool(swimmingPool,SwimmingPoolActionOrder.CHANGING_ROOM_BEFORE_LOCKER))
        );

        for (Thread thread : threads){
            thread.start();
        }

        for (Thread thread : threads){
            try{
                thread.join();
            }catch(InterruptedException e){

            }

        }

        System.out.println("no deadlock");






    }
}
