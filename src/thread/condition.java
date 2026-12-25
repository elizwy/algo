package thread;

import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

public class condition {
    static volatile int number=1;
    static int max=100;
    public static final ReentrantLock lock = new ReentrantLock();

    public static final Condition[] condition = new Condition[]{
            lock.newCondition(),
            lock.newCondition(),
            lock.newCondition(),
    };

    public static void main(String[] args) {
        new Thread(()->print("A",1)).start();
        new Thread(()->print("B",2)).start();
        new Thread(()->print("C",0)).start();
    }

    public static void print(String threadName,int parity){
        while(number<max){
            lock.lock();
            try {
                while (number % 3 != parity){
                    condition[parity].await();
                }
                System.out.println(threadName+":"+number++);
                condition[(parity + 1) % 3].signal();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }finally {
                lock.unlock();
            }
        }
    }

}
