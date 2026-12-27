package ds;

public class MyArrayList {
    private Object[] data = new Object[10];
    private int count = 0;

    public void add(Object ele) { addIndex(ele, count); }

    public void addIndex(Object ele, int index) {
        if (index < 0 || index > count) throw new IndexOutOfBoundsException();
        if (count == data.length) increase();
        for (int i = count - 1; i >= index; i--) data[i + 1] = data[i];
        data[index] = ele;
        count++;
    }

    public Object get(int index) { check(index); return data[index]; }

    public void set(Object ele, int index) { check(index); data[index] = ele; }

    public void remove(int index) {
        check(index);
        for (int i = index; i < count - 1; i++) data[i] = data[i + 1];
        data[--count] = null;
    }

    public boolean contains(Object key) {
        for (int i = 0; i < count; i++)
            if (data[i].equals(key)) return true;
        return false;
    }

    public int size() { return count; }

    public boolean isEmpty() { return count == 0; }

    private void check(int index) {
        if (index < 0 || index >= count) throw new IndexOutOfBoundsException();
    }

    private void increase() {
        Object[] bigger = new Object[data.length + 5];
        for (int i = 0; i < data.length; i++) bigger[i] = data[i];
        data = bigger;
    }
}
