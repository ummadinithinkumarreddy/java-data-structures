package ds;

import java.util.NoSuchElementException;

public class MyQueue {
    private Node first, last;
    private int count = 0;

    public void add(Object ele) {
        Node n = new Node(ele);
        if (first == null) first = n; else last.next = n;
        last = n;
        count++;
    }

    public Object peek() {
        if (first == null) throw new NoSuchElementException();
        return first.ele;
    }

    public Object poll() {
        Object key = peek();
        first = first.next;
        count--;
        return key;
    }

    public int size() { return count; }

    public boolean isEmpty() { return count == 0; }
}
