package module15.task1;

public class ThreeThreads {
    public static void main(String[] args) throws InterruptedException {
        //System.out.println("Thread '" + Thread.currentThread().getName() + "' starts");
        Thread thread1 = new Thread(()->{
            for (int i = 1; i <= 5; i++) {
                System.out.println("This is '" + Thread.currentThread().getName() + "', massage " + i);
            }
        }, "Thread 1");
        Thread thread2 = new Thread(()->{
            for (int i = 1; i <= 5; i++) {
                System.out.println("This is '" + Thread.currentThread().getName() + "', massage " + i);
            }
        }, "Thread 2");
        Thread thread3 = new Thread(()->{
            try {
                thread1.join();
                thread2.join();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            for (int i = 1; i <= 5; i++) {
                System.out.println("This is '" + Thread.currentThread().getName() + "', massage " + i);
            }
        }, "Thread 3");
        thread1.start();
        thread2.start();
        thread3.start();
        //thread3.join();
        //System.out.println("Thread '" + Thread.currentThread().getName() + "' finishes");
    }
}
