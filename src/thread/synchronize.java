package thread;

public class synchronize {
    static volatile int number=1;
    static int max=100;
    static volatile Object A = new Object();


    public static void main(String[] args) {
       new Thread(()->print(0),"线程A").start();
       new Thread(()->print(1),"线程B").start();
    }

    public static void print(int parity){
        synchronized (A){
            while(number <100){
                while (number < 100 && number % 2 == parity){
                    try {
                        A.wait();
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        return;
                    }
                }
                if(number > max){
                    break;
                }
                System.out.println(Thread.currentThread().getName() + ":" + number);
                number++;
                A.notifyAll();
            }
        }
    }


}
