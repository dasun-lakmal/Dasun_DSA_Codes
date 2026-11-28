public class LinkedListFIFOQueue {

    private static final class Slot {
        int val;
        Slot after;

        Slot(int val) {
            this.val = val;
        }
    }

    private Slot out;
    private Slot in;

    public void enqueue(int value) {
        Slot s = new Slot(value);
        if (in == null) {
            out = in = s;
        } else {
            in.after = s;
            in = s;
        }
    }

    public int dequeue() {
        if (out == null) {
            throw new RuntimeException("Queue underflow");
        }
        int outVal = out.val;
        out = out.after;
        if (out == null) {
            in = null;
        }
        return outVal;
    }

    public int peek() {
        if (out == null) {
            throw new RuntimeException("Queue underflow");
        }
        return out.val;
    }

    public boolean isEmpty() {
        return out == null;
    }

    public void display() {
        for (Slot s = out; s != null; s = s.after) {
            System.out.print(s.val + " -> ");
        }
        System.out.println("null");
    }

    public static void main(String[] args) {
        LinkedListFIFOQueue q = new LinkedListFIFOQueue();

        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);

        q.display();

        System.out.println("Front: " + q.peek());
        System.out.println("Removed: " + q.dequeue());

        q.display();
    }
}