package thread;

import java.util.concurrent.Semaphore;

public class semaphore {

    public static int number = 1;
    public static int max = 100;

    public static void main(String[] args) {
        Semaphore semaphoreA = new Semaphore(1);
        Semaphore semaphoreB = new Semaphore(0);
        Semaphore semaphoreC = new Semaphore(0);

        new Thread(() -> print("A", semaphoreA, semaphoreB)).start();
        new Thread(() -> print("B", semaphoreB, semaphoreC)).start();
        new Thread(() -> print("C", semaphoreC, semaphoreA)).start();
    }

    public static void print(String threadName, Semaphore current, Semaphore next) {
        try {
            while (number <= max) {
                current.acquire();
                if(number <= max){
                    System.out.println(threadName + ":" + number++);
                    next.release();
                }

            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return;
        }
    }
}
