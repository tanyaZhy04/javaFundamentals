package module15.task3;

public class RussianDoll {
    public static void main(String[] args) {
        Thread threadOne = new Thread(()->{
            RussianDoll.printMessage();
            Thread threadTwo = new Thread(()->{
                for (int i = 0; i < 3; i++) {
                    RussianDoll.printMessage();
                }
                Thread threadThree = new Thread(()->{
                    for (int i = 0; i < 5; i++) {
                        RussianDoll.printMessage();
                    }
                },"threadThree");
                threadThree.start();
            }, "threadTwo");
            threadTwo.start();
        },"threadOne");
        threadOne.start();
    }

    static void printMessage(){
        System.out.printf("Thread '%s'%n", Thread.currentThread().getName());
    }
}
