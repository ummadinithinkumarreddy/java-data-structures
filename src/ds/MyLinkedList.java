package ds;

/** Doubly linked list. */
public class MyLinkedList {
    private Node head, tail;
    private int count = 0;

    public void add(Object ele) { addIndex(ele, count); }

    public void addFirst(Object ele) { addIndex(ele, 0); }

    public void addIndex(Object ele, int index) {
        if (index < 0 || index > count) throw new IndexOutOfBoundsException();
        Node n = new Node(ele);
        Node after = index == count ? null : node(index);
        Node before = after == null ? tail : after.prev;
        n.prev = before;
        n.next = after;
        if (before == null) head = n; else before.next = n;
        if (after == null) tail = n; else after.prev = n;
        count++;
    }

    public Object remove(int index) {
        Node n = node(index);
        if (n.prev == null) head = n.next; else n.prev.next = n.next;
        if (n.next == null) tail = n.prev; else n.next.prev = n.prev;
        count--;
        return n.ele;
    }

    public Object get(int index) { return node(index).ele; }

    public boolean contains(Object key) {
        for (Node c = head; c != null; c = c.next)
            if (c.ele.equals(key)) return true;
        return false;
    }

    public void display() {
        for (Node c = head; c != null; c = c.next) System.out.print(c.ele + " ");
        System.out.println();
    }

    public void reverseDisplay() {
        for (Node c = tail; c != null; c = c.prev) System.out.print(c.ele + " ");
        System.out.println();
    }

    public int size() { return count; }

    public boolean isEmpty() { return count == 0; }

    private Node node(int index) {
        if (index < 0 || index >= count) throw new IndexOutOfBoundsException();
        Node c = head;
        for (int i = 0; i < index; i++) c = c.next;
        return c;
    }
}
