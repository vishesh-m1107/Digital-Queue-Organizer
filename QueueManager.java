import java.util.LinkedList;
import java.util.Queue;

public class QueueManager {
    private Queue<Ticket> normalQueue;
    private Queue<Ticket> priorityQueue;
    private int tokenCounter;
    private int avgServiceTimeMinutes;

    public QueueManager(int avgServiceTimeMinutes) {
        this.normalQueue = new LinkedList<>();
        this.priorityQueue = new LinkedList<>();
        this.tokenCounter = 1;
        this.avgServiceTimeMinutes = avgServiceTimeMinutes;
    }

    public Ticket addPerson(String name, boolean isPriority) {
        Ticket ticket = new Ticket(tokenCounter++, name, isPriority);
        if (isPriority) {
            priorityQueue.add(ticket);
        } else {
            normalQueue.add(ticket);
        }
        return ticket;
    }

    public Ticket serveNext() {
        if (!priorityQueue.isEmpty()) {
            return priorityQueue.poll();
        } else if (!normalQueue.isEmpty()) {
            return normalQueue.poll();
        }
        return null;
    }

    public int getEstimatedWaitMinutes(Ticket ticket) {
        int position;
        if (ticket.isPriority()) {
            position = getPosition(priorityQueue, ticket);
        } else {
            position = priorityQueue.size() + getPosition(normalQueue, ticket);
        }
        return position * avgServiceTimeMinutes;
    }

    private int getPosition(Queue<Ticket> queue, Ticket ticket) {
        int pos = 0;
        for (Ticket t : queue) {
            pos++;
            if (t.getTokenNumber() == ticket.getTokenNumber()) {
                break;
            }
        }
        return pos;
    }

    public void displayQueue() {
        System.out.println("\n--- Current Queue ---");
        if (priorityQueue.isEmpty() && normalQueue.isEmpty()) {
            System.out.println("Queue is empty.");
            return;
        }
        for (Ticket t : priorityQueue) {
            System.out.println(t);
        }
        for (Ticket t : normalQueue) {
            System.out.println(t);
        }
        System.out.println("----------------------\n");
    }

    public int totalWaiting() {
        return normalQueue.size() + priorityQueue.size();
    }
}
