import net.sf.saxon.expr.Component;

import java.util.ArrayList;
import java.util.List;

public class ArrayDeque<T> implements Deque<T> {

    private int size;
    private T[] items;
    private int nextFirst;
    private int nextLast;
    private static final int FACTOR = 2;
    private static final int MAX_SIZE = 8;

    public ArrayDeque() {
        this.size = 0;
        this.items = (T[]) new Object[MAX_SIZE];
        this.nextLast = 0;
        this.nextFirst = items.length - 1;
    }

    @Override
    public void addFirst(T x) {
        items[nextFirst] = x;
        size++;
        nextFirst = (nextFirst - 1) % items.length;
        if (size == items.length) {
            resizeUp(size * FACTOR);
        }
    }

    @Override
    public void addLast(T x) {
        items[nextLast] = x;
        size++;
        nextLast++;
        if (size == items.length) {
            resizeUp(size * FACTOR);
        }
    }

    @Override
    public List<T> toList() {
        List<T> newList = new ArrayList<>();
        int newNextFirst = nextFirst;
        if (nextFirst == items.length - 1) { // When addFirst() hasn't been used yet
            newNextFirst = -1;
        }
        for (int i = newNextFirst + 1; i != nextLast; i = (i + 1) % items.length) {
            newList.add(items[i]);
        }
        return newList;
    }

    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public T removeFirst() {
        if (this.isEmpty()) {
            return null;
        }
        nextFirst = (nextFirst + 1) % items.length;
        T temp = items[nextFirst];
        items[nextFirst] = null;
        size--;
        return temp;
    }

    @Override
    public T removeLast() {
        if (this.isEmpty()) {
            return null;
        }
        nextLast = (nextLast - 1) % items.length;
        T temp = items[nextLast];
        items[nextLast] = null;
        size--;
        
        return temp;
    }

    @Override
    public T get(int index) {
        List<T> newList = this.toList();
        if (index < 0 || index > newList.size() || newList.size() == 0) {
            return null;
        } else {
            return newList.get(index);
        }
    }

    private void resizeUp(int size) {
        int newNextFirst, counter;
        T[] a = (T[]) new Object[size];
        if (nextFirst == items.length - 1) {
            newNextFirst = -1;
            counter = 0;
        } else {
            newNextFirst = nextFirst + items.length;
            counter = nextFirst + 1; }
        for (int i = newNextFirst + 1; i != nextLast; i = (i + 1) % a.length) {
            a[i] = items[counter];
            counter = (counter + 1) % items.length; }
        if (newNextFirst != -1) {
            nextFirst = newNextFirst;
        } else {
            nextFirst = a.length - 1;
        }
        items = a;
    }
    public static void main(String[] args) {
        Deque<Character> ad1 = new ArrayDeque<>();

        ad1.addFirst('a');
        ad1.addFirst('b');
        ad1.addFirst('c');
        ad1.addFirst('d');
        ad1.addFirst('e');
        ad1.addFirst('f');
        ad1.addFirst('g');
        ad1.addFirst('h');
        ad1.addFirst('i');
        List<Character> thing = ad1.toList();
        System.out.println(thing);
    }
}