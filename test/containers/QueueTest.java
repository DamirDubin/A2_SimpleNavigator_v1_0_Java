package containers;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class QueueTest {

    @Test
    void newQueue_isEmpty() {
        Queue q = new Queue();
        assertTrue(q.isEmpty());
        assertEquals(0, q.size());
    }

    @Test
    void push_increasesSize() {
        Queue q = new Queue();
        q.push(1);
        q.push(2);
        q.push(3);
        assertEquals(3, q.size());
        assertFalse(q.isEmpty());
    }

    @Test
    void pop_returnsFirstPushed_fifoOrder() {
        Queue q = new Queue();
        q.push(10);
        q.push(20);
        q.push(30);

        assertEquals(10, q.pop());
        assertEquals(20, q.pop());
        assertEquals(30, q.pop());
    }

    @Test
    void pop_removesElement() {
        Queue q = new Queue();
        q.push(42);
        q.pop();
        assertTrue(q.isEmpty());
        assertEquals(0, q.size());
    }

    @Test
    void pop_onEmpty_throwsException() {
        Queue q = new Queue();
        assertThrows(RuntimeException.class, q::pop);
    }

    @Test
    void front_returnsFirstWithoutRemoving() {
        Queue q = new Queue();
        q.push(5);
        q.push(7);
        assertEquals(5, q.front());
        assertEquals(5, q.front());
        assertEquals(2, q.size());
    }

    @Test
    void front_onEmpty_throwsException() {
        Queue q = new Queue();
        assertThrows(RuntimeException.class, q::front);
    }

    @Test
    void back_returnsLastWithoutRemoving() {
        Queue q = new Queue();
        q.push(5);
        q.push(7);
        assertEquals(7, q.back());
        assertEquals(7, q.back());
        assertEquals(2, q.size());
    }

    @Test
    void back_onEmpty_throwsException() {
        Queue q = new Queue();
        assertThrows(RuntimeException.class, q::back);
    }
}