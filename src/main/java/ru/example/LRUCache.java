package ru.example;

import java.util.*;

public class LRUCache {

    private final int capacity;
    private final Map<Integer, Node> map = new HashMap<>();
    private final Node begin = new Node(0, 0);
    private final Node end = new Node(0, 0);

    public LRUCache(int capacity) {
        this.capacity = capacity;
        begin.next = end;
        end.prev = begin;
    }

    public int get(int key) {
        if (!map.containsKey(key)) {
            return -1;
        }
        Node node = map.get(key);
        delete(node);
        addBegin(node);
        return node.value;
    }

    public void put(int key, int value) {
        if (map.containsKey(key)) {
            Node node = map.get(key);
            node.value = value;
            delete(node);
            addBegin(node);
            return;
        }

        if (map.size() == capacity) {
            Node node = end.prev;
            delete(node);
            map.remove(node.key);
        }

        addBegin(new Node(key, value));
    }

    private void addBegin(Node node) {
        node.next = begin.next;
        node.next.prev = node;

        begin.next = node;
        node.prev = begin;

        map.put(node.key, node);
    }

    private void delete(Node node) {
        node.prev.next = node.next;
        node.next.prev = node.prev;
    }

    public static class Node {

        public Node(int key, int value) {
            this.key = key;
            this.value = value;
        }

        public int key;
        public int value;
        public Node prev;
        public Node next;
    }
}
