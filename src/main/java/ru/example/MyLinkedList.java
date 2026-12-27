package ru.example;

public class MyLinkedList {

    private final Node head;
    private final Node tail;
    private int size;

    public MyLinkedList() {
        head = new Node(0);
        tail = new Node(0);
        head.next = tail;
        tail.prev = head;
        size = 0;
    }

    public int get(int index) {
        if (index >= size) {
            return -1;
        }
        return findElementByIndex(index).value;
    }

    public void addAtHead(int val) {
        Node node = new Node(val);
        node.next = head.next;
        head.next.prev = node;
        head.next = node;
        node.prev = head;
        size++;
    }

    public void addAtTail(int val) {
        Node node = new Node(val);
        node.prev = tail.prev;
        tail.prev.next = node;
        node.next = tail;
        tail.prev = node;
        size++;
    }

    public void addAtIndex(int index, int val) {
        if (index == size - 1) {
            addAtTail(val);
            return;
        }
        if (index == 0) {
            addAtHead(val);
            return;
        }

        Node node = findElementByIndex(index);
        Node newNode = new Node(val);

        newNode.prev = node.prev;
        node.prev.next = newNode;
        newNode.next = node.next;
        node.next.prev = newNode;
        size++;
    }

    public void deleteAtIndex(int index) {
        if (index == size - 1) {
            tail.prev = tail.prev.prev;
            tail.prev.next = tail;
            size--;
            return;
        }
        if (index == 0) {
            head.next = head.next.next;
            head.next.prev = head;
            size--;
            return;
        }
        Node node = findElementByIndex(index);
        node.prev.next = node.next;
        node.next.prev = node.prev;
        size--;
    }

    private Node findElementByIndex(int index) {
        int middle = size / 2;
        Node tmp;
        int ind;
        if (index < middle) {
            tmp = head.next;
            ind = 0;
            while (ind < index) {
                tmp = tmp.next;
                ind++;
            }
        } else {
            tmp = tail.prev;
            ind = size - 1;
            while (ind > index) {
                tmp = tmp.prev;
                ind--;
            }
        }
        return tmp;
    }

    public static class Node {

        public Node(int value) {
            this.value = value;
        }

        int value;
        Node next;
        Node prev;
    }
}
