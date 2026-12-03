
package Thread;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.CyclicBarrier;
import java.util.concurrent.BrokenBarrierException;
import java.util.concurrent.atomic.AtomicInteger;

public class Threads {

    private final AtomicBoolean busy1 = new AtomicBoolean(false);
    private final AtomicBoolean busy2 = new AtomicBoolean(false);
    private final CyclicBarrier barrier = new CyclicBarrier(2);
    private final AtomicInteger atomicInteger = new AtomicInteger(1);

    public void threadSimulation() {

        Runnable task1 = () -> {
            while (true) {
                try {
                    busy1.set(true);

                    barrier.await();

                    if (busy2.get()) {
                        busy1.set(false);
                    }

                    barrier.await();

                    while (atomicInteger.get() != 1)
                        Thread.yield();

                    IO.println("1");
                    atomicInteger.set(2);

                } catch (InterruptedException | BrokenBarrierException e) {
                    Thread.currentThread().interrupt();
                    return;
                }
            }
        };

        Runnable task2 = () -> {
            while (true) {
                try {
                    busy2.set(true);

                    barrier.await();

                    if (busy1.get()) {
                        busy2.set(false);
                    }

                    barrier.await();

                    while (atomicInteger.get() != 2)
                        Thread.yield();

                    IO.println("2");
                    atomicInteger.set(1);

                } catch (InterruptedException | BrokenBarrierException e) {
                    Thread.currentThread().interrupt();
                    return;
                }
            }
        };

        new Thread(task1).start();
        new Thread(task2).start();
    }
}
