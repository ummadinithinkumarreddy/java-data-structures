package ds;

public class Main {
    public static void main(String[] args) {
        MyArrayList list = new MyArrayList();
        for (int i = 1; i <= 12; i++) list.add(i * 10);
        list.remove(0);
        System.out.println("ArrayList size: " + list.size() + ", first: " + list.get(0));

        MyLinkedList linked = new MyLinkedList();
        linked.add(10);
        linked.add(30);
        linked.addIndex(20, 1);
        linked.addFirst(5);
        linked.display();
        linked.reverseDisplay();

        MyStack stack = new MyStack();
        stack.push(1);
        stack.push(2);
        System.out.println("Stack pop: " + stack.pop());

        MyQueue queue = new MyQueue();
        queue.add(1);
        queue.add(2);
        System.out.println("Queue poll: " + queue.poll());

        MyHashSet set = new MyHashSet();
        set.add("Java");
        System.out.println("Duplicate added? " + set.add("Java"));

        BinarySearchTree tree = new BinarySearchTree();
        for (int k : new int[] {50, 30, 70, 20, 40}) tree.add(k);
        tree.remove(30);
        System.out.println("In-order:");
        tree.in_order();
    }
}
