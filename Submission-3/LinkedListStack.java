public class LinkedListStack {

    private static final class Cell {
        int val;
        Cell below;

        Cell(int val) {
            this.val = val;
        }
    }

    private Cell apex;

    public void push(int value) {
        Cell c = new Cell(value);
        c.below = apex;
        apex = c;
    }

    public int pop() {
        if (apex == null) {
            throw new RuntimeException("Stack underflow");
        }
        int out = apex.val;
        apex = apex.below;
        return out;
    }

    public int peek() {
        if (apex == null) {
            throw new RuntimeException("Stack underflow");
        }
        return apex.val;
    }

    public boolean isEmpty() {
        return apex == null;
    }

    public void display() {
        for (Cell c = apex; c != null; c = c.below) {
            System.out.println(c.val);
        }
    }

    public static void main(String[] args) {
        LinkedListStack s = new LinkedListStack();

        s.push(10);
        s.push(20);
        s.push(30);

        s.display();

        System.out.println("Top: " + s.peek());
        System.out.println("Removed: " + s.pop());

        s.display();
    }
}