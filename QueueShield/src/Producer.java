import java.util.concurrent.BlockingQueue;

public class Producer implements Runnable {

    private BlockingQueue<Request> queue;

    public Producer(
            BlockingQueue<Request> queue) {
        this.queue = queue;
    }

    @Override
    public void run() {

        for (int i = 0; i < 15; i++) {
            Request request = new Request("REQ-" + i);

            try {
                queue.put(request);
                System.out.println("Added: " + request);
                Thread.sleep(500);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
