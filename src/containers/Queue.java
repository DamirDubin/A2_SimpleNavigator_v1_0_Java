package containers;

import java.util.ArrayList;

public class Queue {

    private final ArrayList<Integer> data;

    public Queue() {
        data = new ArrayList<>();
    }

    public void push(int value) {
        data.add(value);
    }

    public int pop() {
        if (isEmpty()) {
            throw new RuntimeException("Queue is empty");
        }
        return data.remove(0);
    }

    public int front() {
        if (isEmpty()) {
            throw new RuntimeException("Queue is empty");
        }
        return data.get(0);
    }

    public int back() {
        if (isEmpty()) {
            throw new RuntimeException("Queue is empty");
        }
        return data.get(data.size() - 1);
    }

    public boolean isEmpty() {
        return data.isEmpty();
    }

    public int size() {
        return data.size();
    }
}