package ru.example;

public class MyCircularQueue {

    private final int capacity;

    private ListNode start;
    private ListNode end;
    private int size;

    public MyCircularQueue(int k) {
        capacity = k;
    }

    public boolean enQueue(int value) {
        if (isFull()) {
            return false;
        }

        ListNode newNode = new ListNode(value);

        if (isEmpty()) {
            start = newNode;
        } else {
            end.next = newNode;
        }

        end = newNode;
        size++;

        return true;
    }

    public boolean deQueue() {
        if (isEmpty()) {
            return false;
        }

        start = start.next;
        size--;

        if (isEmpty()) {
            end = null;
        }

        return true;
    }

    public int Front() {
        if (isEmpty()) {
            return -1;
        }

        return start.val;
    }

    public int Rear() {
        if (isEmpty()) {
            return -1;
        }

        return end.val;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public boolean isFull() {
        return size == capacity;
    }

    private static class ListNode {
        int val;
        ListNode next;

        ListNode(int val) {
            this.val = val;
        }
    }
}


