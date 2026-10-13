package containers;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class StackTest {

    @Test
    void newStack_isEmpty() {
        Stack s = new Stack();
        assertTrue(s.isEmpty());
        assertEquals(0, s.size());
    }

    @Test
    void push_increasesSize() {
        Stack s = new Stack();
        s.push(1);
        s.push(2);
        s.push(3);
        assertEquals(3, s.size());
        assertFalse(s.isEmpty());
    }

    @Test
    void pop_returnsLastPushed_lifoOrder() {
        Stack s = new Stack();
        s.push(10);
        s.push(20);
        s.push(30);
        assertEquals(30, s.pop());
        assertEquals(20, s.pop());
        assertEquals(10, s.pop());
    }

    @Test
    void pop_removesElement() {
        Stack s = new Stack();
        s.push(42);
        s.pop();
        assertTrue(s.isEmpty());
        assertEquals(0, s.size());
    }

    @Test
    void pop_onEmpty_throwsException() {
        Stack s = new Stack();
        assertThrows(RuntimeException.class, s::pop);
    }

    @Test
    void top_returnsLastWithoutRemoving() {
        Stack s = new Stack();
        s.push(5);
        s.push(7);
        assertEquals(7, s.top());
        assertEquals(7, s.top());
        assertEquals(2, s.size());
    }

    @Test
    void top_onEmpty_throwsException() {
        Stack s = new Stack();
        assertThrows(RuntimeException.class, s::top);
    }

    @Test
    void push_manyElements_worksWithResize() {
        Stack s = new Stack();
        for (int i = 1; i <= 1000; i++) {
            s.push(i);
        }
        assertEquals(1000, s.size());
        assertEquals(1000, s.top());
        assertEquals(1000, s.pop());
        assertEquals(999, s.pop());
    }
}