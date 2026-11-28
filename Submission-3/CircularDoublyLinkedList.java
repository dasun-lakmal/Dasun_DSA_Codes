public class CircularDoublyLinkedList {

    private static final class Entry {
        int val;
        Entry fwd;
        Entry bwd;

        Entry(int val) {
            this.val = val;
        }
    }

    private Entry start;
    private Entry end;

    public void insertFirst(int value) {
        Entry e = new Entry(value);
        if (start == null) {
            start = end = e;
            e.fwd = e;
            e.bwd = e;
            return;
        }
        e.fwd = start;
        e.bwd = end;
        end.fwd = e;
        start.bwd = e;
        start = e;
    }

    public void insertLast(int value) {
        Entry e = new Entry(value);
        if (start == null) {
            start = end = e;
            e.fwd = e;
            e.bwd = e;
            return;
        }
        e.fwd = start;
        e.bwd = end;
        end.fwd = e;
        start.bwd = e;
        end = e;
    }

    public void insertAtPosition(int value, int pos) {
        if (pos < 1) {
            return;
        }
        if (pos == 1) {
            insertFirst(value);
            return;
        }
        if (start == null) {
            return;
        }

        Entry walker = start;
        for (int i = 1; i < pos - 1; i++) {
            if (walker == end) {
                return;
            }
            walker = walker.fwd;
        }

        if (walker == end) {
            insertLast(value);
            return;
        }

        Entry e = new Entry(value);
        e.fwd = walker.fwd;
        e.bwd = walker;
        walker.fwd.bwd = e;
        walker.fwd = e;
    }

    public void insertAfter(int value, int key) {
        if (start == null) {
            return;
        }

        Entry walker = start;
        while (walker.val != key) {
            walker = walker.fwd;
            if (walker == start) {
                return;
            }
        }

        if (walker == end) {
            insertLast(value);
            return;
        }

        Entry e = new Entry(value);
        e.fwd = walker.fwd;
        e.bwd = walker;
        walker.fwd.bwd = e;
        walker.fwd = e;
    }

    public void insertBefore(int value, int key) {
        if (start == null) {
            return;
        }

        Entry walker = start;
        while (walker.val != key) {
            walker = walker.fwd;
            if (walker == start) {
                return;
            }
        }

        if (walker == start) {
            insertFirst(value);
            return;
        }

        Entry e = new Entry(value);
        e.fwd = walker;
        e.bwd = walker.bwd;
        walker.bwd.fwd = e;
        walker.bwd = e;
    }

    public void deleteLast() {
        if (start == null) {
            return;
        }
        if (start == end) {
            start = end = null;
            return;
        }
        end = end.bwd;
        end.fwd = start;
        start.bwd = end;
    }

    public void deleteAtPosition(int pos) {
        if (start == null || pos < 1) {
            return;
        }

        Entry walker = start;
        for (int i = 1; i < pos; i++) {
            if (walker == end) {
                return;
            }
            walker = walker.fwd;
        }

        if (walker == end) {
            deleteLast();
            return;
        }

        if (walker == start) {
            start = start.fwd;
            start.bwd = end;
            end.fwd = start;
            return;
        }

        walker.bwd.fwd = walker.fwd;
        walker.fwd.bwd = walker.bwd;
    }

    public static void main(String[] args) {
        CircularDoublyLinkedList list = new CircularDoublyLinkedList();

        list.insertFirst(20);
        list.insertFirst(10);
        list.insertLast(40);
        list.insertAtPosition(30, 3);
        list.insertAfter(35, 30);
        list.insertBefore(15, 20);
        list.deleteLast();
        list.deleteAtPosition(2);
    }
}