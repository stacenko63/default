package ru.example;

import java.util.HashMap;
import java.util.Map;
import java.util.TreeSet;

public class NumberContainers {

    private final Map<Integer, Integer> indexMap = new HashMap<>();
    private final Map<Integer, TreeSet<Integer>> valueMap = new HashMap<>();

    public NumberContainers() {}

    public void change(int index, int number) {
        if (indexMap.containsKey(index)) {
            TreeSet<Integer> set = valueMap.get(indexMap.get(index));
            set.remove(index);
        }

        indexMap.put(index, number);

        valueMap.computeIfAbsent(number, (_) -> new TreeSet<>());
        valueMap.get(number).add(index);
    }

    public int find(int number) {
        if (!valueMap.containsKey(number) || valueMap.get(number).isEmpty()) {
            return -1;
        }

        return valueMap.get(number).getFirst();
    }
}
