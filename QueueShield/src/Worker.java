import java.util.concurrent.BlockingQueue;

public class Worker implements Runnable {
    private BlockingQueue<Request> queue;

    private String workerName;

    public Worker(BlockingQueue<Request> queue,
            String workerName) {
        this.queue = queue;
        this.workerName = workerName;
    }

    @Override
    public void run() {
        int processedCount = 0;

        while (processedCount < 5) {
            try {
                Request request = queue.take();

                System.out.println(workerName + "processed :" + request);
                processedCount++;

            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
