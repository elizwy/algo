package thread;

import java.util.concurrent.locks.LockSupport;

public class locksupport {
    private static final Thread[] threads =new Thread[3];
    private static volatile int state = 1;
    public static void main(String[] args) {
        for (int i = 0; i < 3; i++) {
            final int target = i;
            threads[i] = new Thread(()->print(target));
        }
        for(Thread thread: threads){
            thread.start();
        }
    }

    public static void print(int threadIndex){
        while(state <= 100){
            while (state % 3 != threadIndex){
                LockSupport.park();
            }
            if(state <=100){
                System.out.println(threadIndex+":"+state);
                state++;
                LockSupport.unpark(threads[(threadIndex+1)%3]);
            }

        }
    }
}
