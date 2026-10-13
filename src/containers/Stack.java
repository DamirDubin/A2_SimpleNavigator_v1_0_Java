package containers;

import java.util.ArrayList;

public class Stack {

    private final ArrayList<Integer> data;

    public Stack() {
        data = new ArrayList<>();
    }

    public void push(int value) {
        data.add(value);
    }

    public int pop() {
        if (isEmpty()) {
            throw new RuntimeException("Stack is empty");
        }
        return data.remove(data.size() - 1);
    }
//посмотреть верхний эл
    public int top() {
        if (isEmpty()) {
            throw new RuntimeException("Stack is empty");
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