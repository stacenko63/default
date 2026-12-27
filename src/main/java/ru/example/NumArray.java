package ru.example;

public class NumArray {

    private final int[] fenwickTree;
    private final int[] nums;

    public NumArray(int[] nums) {
        this.nums = new int[nums.length];
        this.fenwickTree = new int[nums.length + 1];

        for (int i = 0; i < nums.length; i++) {
            this.nums[i] = nums[i];
            add(i, nums[i]);
        }
    }

    public void update(int index, int val) {
        int delta = val - nums[index];
        nums[index] = val;
        add(index, delta);
    }

    private void add(int index, int delta) {
        int idx = index + 1;
        while (idx <= nums.length) {
            fenwickTree[idx] += delta;
            idx += idx & -idx;
        }
    }

    private int prefixSum(int index) {
        int idx = index + 1;
        int sum = 0;
        while (idx > 0) {
            sum += fenwickTree[idx];
            idx -= idx & -idx;
        }
        return sum;
    }

    public int sumRange(int left, int right) {
        return prefixSum(right) - prefixSum(left - 1);
    }
}
