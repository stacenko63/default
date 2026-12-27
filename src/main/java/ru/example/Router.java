package ru.example;

import java.util.*;

public class Router {

    private final Set<Packet> set = new HashSet<>();
    private final Queue<Packet> queue = new ArrayDeque<>();
    private final Map<Integer, DestinationPackets> destinations = new HashMap<>();

    private final int capacity;
    private int size = 0;

    public Router(int memoryLimit) {
        this.capacity = memoryLimit;
    }

    public boolean addPacket(int source, int destination, int timestamp) {
        Packet packetToAdd = new Packet(source, destination, timestamp);

        if (!set.add(packetToAdd)) {
            return false;
        }
        if (size == capacity) {
            forwardPacket();
        }

        queue.add(packetToAdd);

        DestinationPackets destinationPackets = destinations.computeIfAbsent(destination, (_) -> new DestinationPackets());
        destinationPackets.timestamps.add(timestamp);

        size++;
        return true;
    }

    public int[] forwardPacket() {
        if (size == 0) {
            return new int[]{};
        }

        Packet packet = queue.poll();
        set.remove(packet);
        size--;

        DestinationPackets destinationPackets = destinations.getOrDefault(packet.destination, new DestinationPackets());
        destinationPackets.currentIndex++;

        if (destinationPackets.currentIndex == destinationPackets.timestamps.size()) {
            destinations.remove(packet.destination);
        }

        return new int[]{packet.source, packet.destination, packet.timestamp};
    }

    public int getCount(int destination, int startTime, int endTime) {
        DestinationPackets destinationPackets = destinations.getOrDefault(destination, new DestinationPackets());
        if (destinationPackets.timestamps.isEmpty()) {
            return 0;
        }

        int left = lowerBound(destinationPackets.timestamps, startTime, destinationPackets.currentIndex);
        int right = lowerBound(destinationPackets.timestamps, endTime + 1, destinationPackets.currentIndex);

        return right - left;
    }

    private int lowerBound(List<Integer> timestamps, int startTime, int left) {
        int right = timestamps.size() - 1;
        while (left <= right) {
            int middle = left + (right - left) / 2;
            if (timestamps.get(middle) < startTime) {
                left = middle + 1;
            } else if (timestamps.get(middle) > startTime) {
                right = middle - 1;
            } else {
                return middle;
            }
        }
        return left;
    }

    public record Packet(int source, int destination, int timestamp) {}

    public static class DestinationPackets {
        int currentIndex = 0;
        List<Integer> timestamps = new ArrayList<>();
    }
}

