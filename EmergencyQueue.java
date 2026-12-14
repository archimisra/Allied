package threads;

import java.util.LinkedList;
import java.util.Queue;

public class EmergencyQueue {
    private final Queue<String> queue = new LinkedList<>();

    public synchronized void produce(String task) throws InterruptedException {
        queue.add(task);
        System.out.println("[SOS Dispatcher] Emergency Task Added: " + task);
        notifyAll();
    }

    public synchronized void consume() throws InterruptedException {
        while (queue.isEmpty()) wait();
        String task = queue.poll();
        System.out.println("[Ambulance Assigned] Dispatched unit for: " + task);
    }
}