import java.util.ArrayList;
import java.util.List;

public class LinkedListDeque<T> implements Deque<T> {

    private class Node {
        private T item;
        private Node prev;
        private Node next;
        public Node(T item, Node prev, Node next) {
            this.item = item;
            this.prev = prev;
            this.next = next;
        }
    }

    private int size;
    private final Node sentinel;

    public LinkedListDeque() {
        size = 0;
        sentinel = new Node(null, null, null);
        sentinel.next = sentinel;
        sentinel.prev = sentinel;
    }

    @Override
    public void addFirst(T x) {
        sentinel.next = new Node(x, sentinel, sentinel.next);
        sentinel.next.next.prev = sentinel.next;
        size++;
    }

    @Override
    public void addLast(T x) {
        sentinel.prev = new Node(x, sentinel.prev, sentinel);
        sentinel.prev.prev.next = sentinel.prev;
        size++;
    }

    @Override
    public List<T> toList() {
        Node currNode = sentinel.next;
        List<T> printLst = new ArrayList<>();
        if (isEmpty()) {
            return printLst;
        }
        for (int i = 0; i < size(); i++) {
            printLst.add(currNode.item);
            currNode = currNode.next;
        }
        return printLst;
    }

    @Override
    public boolean isEmpty() {
        return size() == 0;
    }

    @Override
    public int size() {
        return this.size;
    }

    @Override
    public T removeFirst() {
        if (isEmpty()) {
            return null;
        }
        Node removedNode = sentinel.next;
        sentinel.next = sentinel.next.next;
        sentinel.next.prev = sentinel;
        size--;
        return removedNode.item;
    }

    @Override
    public T removeLast() {
        if (isEmpty()) {
            return null;
        }
        Node removedNode = sentinel.prev;
        sentinel.prev = sentinel.prev.prev;
        sentinel.prev.next = sentinel;
        size--;
        return removedNode.item;
    }

    @Override
    public T get(int index) {
        Node currNode = sentinel.next;
        if (index > size() - 1) {
            return null;
        }
        for (int i = 0; i <= index; i++) {
            if (i == index) {
                return currNode.item;
            }
            currNode = currNode.next;
        }
        return null;
    }

    @Override
    public T getRecursive(int index) {
        if (index > size() - 1 || size() == 0) {
            return null;
        }
        return getRecursiveHelper(sentinel.next, 0, index);
    }

    public T getRecursiveHelper(Node currNode, int currPos, int index) {
        if (currPos == index) {
            return currNode.item;
        }
        return getRecursiveHelper(currNode.next, currPos + 1, index);
    }
}
