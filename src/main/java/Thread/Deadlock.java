package Thread;

import java.util.concurrent.CountDownLatch;

public class Deadlock {
    private Object lock1;
    private Object lock2;
    private CountDownLatch countDownLatch;

    public Deadlock(){
        lock1 = new Object();
        lock2 = new Object();
        countDownLatch = new CountDownLatch(2);
    }

    public void deadlockSimulation(){
        Runnable task1 = () -> {
            synchronized (lock1) {
                IO.println(1.1);
                countDownLatch.countDown();

                try {
                    countDownLatch.await();
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }

                synchronized (lock2) {
                    IO.println(1.2);
                }
            }
        };

        Runnable task2 = () -> {
          synchronized (lock2){
              IO.println(2.1);
              countDownLatch.countDown();

              try {
                  countDownLatch.await();
              } catch (InterruptedException e) {
                  throw new RuntimeException(e);
              }

              synchronized (lock1) {
                  IO.println(2.2);
              }
          }
        };

        new Thread(task1).start();
        new Thread(task2).start();

    }
}
