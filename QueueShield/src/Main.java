import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ArrayBlockingQueue;

public class Main {

        public static void main(String[] args)
                        throws InterruptedException {

                BlockingQueue<Request> queue = new ArrayBlockingQueue<>(3);

                // Producer
                Producer producer = new Producer(queue);
                // Worker
                Worker worker1 = new Worker(queue, "Worker-1");
                Worker worker2 = new Worker(queue, "Worker-2");
                Worker worker3 = new Worker(queue, "Worker-3");

                Thread producThread = new Thread(producer);

                Thread workerThread1 = new Thread(worker1);
                Thread workerThread2 = new Thread(worker2);
                Thread workerThread3 = new Thread(worker3);

                producThread.start();
                workerThread1.start();
                workerThread2.start();
                workerThread3.start();
        }
}