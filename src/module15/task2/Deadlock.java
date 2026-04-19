package module15.task2;

import java.util.Objects;

public class Deadlock {
    public static void main(String[] args) {
        Thread mainThread = Thread.currentThread();
        mainThread.setName("mainThread");
        Thread additionalThread = new Thread(() -> {
            System.out.printf("Call join() from '%s'%n", Thread.currentThread().getName());
            try {
                mainThread.join();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            //Never to be output
            System.out.println("Thread '" + Thread.currentThread().getName() + "' ended");
        }, "additionalThread");
        additionalThread.start();
        System.out.printf("Call join() from '%s'%n", Thread.currentThread().getName());
        try {
            additionalThread.join();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        //Never to be output
        System.out.println("Thread '" + Thread.currentThread().getName() + "' ended");
    }
}
