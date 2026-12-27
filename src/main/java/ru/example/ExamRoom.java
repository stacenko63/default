package ru.example;

public class ExamRoom {

    private final boolean[] arr;
    private int maxValue;
    private int minValue;
    private int count = 0;

    public ExamRoom(int n) {
        arr = new boolean[n];
        maxValue = n;
    }

    public int seat() {
        if (count == 0) {
            arr[0] = true;
            count++;
            return 0;
        }
        if (maxValue == arr.length) {
            maxValue -= 1;
            arr[maxValue] = true;
            count++;
            return maxValue;
        }

        minValue = (minValue + maxValue) / 2;
        arr[minValue] = true;
        return minValue;
    }

    public void leave(int p) {
        arr[p] = false;
    }
}
