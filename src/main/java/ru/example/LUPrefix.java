package ru.example;

import java.util.HashSet;
import java.util.Set;

class LUPrefix {

    private final Set<Integer> set = new HashSet<>();
    private int minValue = 0;

    public LUPrefix(int n) {}

    public void upload(int video) {
        set.add(video);
        while (set.contains(minValue + 1)) {
            minValue++;
        }
    }

    public int longest() {
        return minValue;
    }
}
