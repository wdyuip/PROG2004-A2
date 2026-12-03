import java.util.Queue;
import java.util.LinkedList;

/**
 * Part2: Abstract Attraction parent class
 */
public abstract class Attraction {
    private String attractionId;
    private String name;
    protected Staff operator;
    protected Queue<Visitor> waitingQueue;
    protected int batchSize;
    protected int cycleCount;

    public Attraction(String attractionId, String name, int batchSize) {
        if (!attractionId.matches("^[0-9]+$")) {
            throw new IllegalArgumentException("Attraction ID must be digits only");
        }
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be empty");
        }
        if (batchSize <= 0) {
            throw new IllegalArgumentException("Batch size must be positive");
        }
        this.attractionId = attractionId;
        this.name = name;
        this.batchSize = batchSize;
        this.waitingQueue = new LinkedList<>();
        this.cycleCount = 0;
    }

    public String getAttractionId() {
        return attractionId;
    }
    public String getName() {
        return name;
    }
    public Staff getOperator() {
        return operator;
    }
    public void setOperator(Staff operator) {
        this.operator = operator;
    }
    public Queue<Visitor> getWaitingQueue() {
        return waitingQueue;
    }
    public int getBatchSize() {
        return batchSize;
    }
    public int getCycleCount() {
        return cycleCount;
    }
    public void incrementCycle() {
        cycleCount++;
    }

    // 抽象方法，Ride 和 Show 各自实现
    public abstract void runCycle();

    public void addVisitorToQueue(Visitor v) {
        waitingQueue.offer(v);
        System.out.println(v.getName() + " added to queue of " + this.name);
    }
            // Part3 methods
    public boolean isQueueEmpty() {
        return waitingQueue.isEmpty();
    }

    public int getQueueSize() {
        return waitingQueue.size();
    }

    public void printQueue() {
        System.out.println("Queue for " + getName() + ":");
        for (Visitor v : waitingQueue) {
            System.out.println(v);
        }
    }

    // Part4
    public void clearQueue() {
        waitingQueue.clear();
        System.out.println(getName() + " queue cleared.");
    }
}