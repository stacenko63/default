package ru.example;

import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;

public class EventManager {

    private final Map<Integer, Integer> priorityByEvent = new HashMap<>();
    private final TreeMap<Integer, TreeSet<Integer>> eventByPriority = new TreeMap<>((val1, val2) -> Integer.compare(val2, val1));

    public EventManager(int[][] events) {
        for (int[] event : events) {
            priorityByEvent.put(event[0], event[1]);
            eventByPriority.computeIfAbsent(event[1], (_) -> new TreeSet<>());
            eventByPriority.get(event[1]).add(event[0]);
        }
    }

    public void updatePriority(int eventId, int newPriority) {
        int oldPriority = priorityByEvent.get(eventId);
        TreeSet<Integer> set = eventByPriority.get(oldPriority);
        set.remove(eventId);
        if (set.isEmpty()) {
            eventByPriority.remove(oldPriority);
        }
        eventByPriority.computeIfAbsent(newPriority, (_) -> new TreeSet<>());
        eventByPriority.get(newPriority).add(eventId);
        priorityByEvent.put(eventId, newPriority);
    }

    public int pollHighest() {
        if (eventByPriority.isEmpty()) {
            return -1;
        }
        TreeSet<Integer> set = eventByPriority.firstEntry().getValue();
        int result = set.pollFirst();
        if (set.isEmpty()) {
            eventByPriority.pollFirstEntry();
        }
        return result;
    }
}
