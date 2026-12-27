package ru.example;

import java.util.*;

public class TaskManager {

    private final Map<Integer, Integer> userByTask = new HashMap<>();
    private final Map<Integer, Integer> priorityByTask = new HashMap<>();
    private final TreeMap<Integer, TreeSet<Integer>> taskByPriority = new TreeMap<>((val1, val2) -> Integer.compare(val2, val1));

    public TaskManager(List<List<Integer>> tasks) {
        for (List<Integer> el : tasks) {
            add(el.get(0), el.get(1), el.get(2));
        }
    }

    public void add(int userId, int taskId, int priority) {
        userByTask.put(taskId, userId);
        priorityByTask.put(taskId, priority);
        taskByPriority.computeIfAbsent(priority, (_) -> new TreeSet<>((val1, val2) -> Integer.compare(val2, val1)));
        taskByPriority.get(priority).add(taskId);
    }

    public void edit(int taskId, int newPriority) {
        int userId = userByTask.get(taskId);
        rmv(taskId);
        add(userId, taskId, newPriority);
    }

    public void rmv(int taskId) {
        int priority = priorityByTask.get(taskId);
        TreeSet<Integer> set = taskByPriority.get(priority);
        set.remove(taskId);
        if (set.isEmpty()) {
            taskByPriority.remove(priority);
        }
        userByTask.remove(taskId);
    }

    public int execTop() {
        if (taskByPriority.isEmpty()) {
            return -1;
        }
        int taskId = taskByPriority.firstEntry().getValue().first();
        int userId = userByTask.get(taskId);
        rmv(taskId);
        return userId;
    }
}
