/**
 * Part2: Ride subclass, can be inspected
 */
public class Ride extends Attraction implements Inspectable {
    private boolean isUnderInspection;

    public Ride(String attractionId, String name, int batchSize) {
        super(attractionId, name, batchSize);
        this.isUnderInspection = false;
    }

    @Override
    public void performInspection() {
        isUnderInspection = true;
        System.out.println(getName() + " is now under inspection.");
    }

    @Override
    public boolean isInspected() {
        return isUnderInspection;
    }

    public void finishInspection() {
        isUnderInspection = false;
        System.out.println(getName() + " inspection finished.");
    }

    @Override
    public void runCycle() {
        if (isUnderInspection) {
            System.out.println(getName() + " cannot run: under inspection.");
            return;
        }
        if (operator == null) {
            System.out.println(getName() + " cannot run: no operator.");
            return;
        }
        if (waitingQueue.isEmpty()) {
            System.out.println(getName() + " cannot run: queue empty.");
            return;
        }

        System.out.println("\n---- Run cycle for " + getName() + " ----");
        int count = 0;
        while (!waitingQueue.isEmpty() && count < getBatchSize()) {
            Visitor v = waitingQueue.poll();
            System.out.println("Serving visitor: " + v);
            count++;
        }
        incrementCycle();
    }
}