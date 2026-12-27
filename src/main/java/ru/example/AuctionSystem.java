package ru.example;

import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;

public class AuctionSystem {

    private final Map<Integer, Map<Integer, Integer>> amountByUser = new HashMap<>();
    private final Map<Integer, TreeMap<Integer, TreeSet<Integer>>> map = new HashMap<>();

    public AuctionSystem() {}

    public void addBid(int userId, int itemId, int bidAmount) {
        if (amountByUser.containsKey(itemId) && amountByUser.get(itemId).containsKey(userId)) {
            updateBid(userId, itemId, bidAmount);
        }

        map.computeIfAbsent(itemId, (_) -> new TreeMap<>((val1, val2) -> Integer.compare(val2, val1)));
        map.get(itemId).computeIfAbsent(bidAmount, (_) -> new TreeSet<>((val1, val2) -> Integer.compare(val2, val1)));
        map.get(itemId).get(bidAmount).add(userId);

        amountByUser.computeIfAbsent(userId, (_) -> new HashMap<>());
        amountByUser.get(userId).put(itemId, bidAmount);
    }

    public void updateBid(int userId, int itemId, int newAmount) {
        removeBid(userId, itemId);
        addBid(userId, itemId, newAmount);
    }

    public void removeBid(int userId, int itemId) {
        TreeMap<Integer, TreeSet<Integer>> m = map.get(itemId);
        TreeSet<Integer> s = m.get(amountByUser.get(userId).get(itemId));
        s.remove(userId);
        if (s.isEmpty()) {
            map.get(itemId).remove(amountByUser.get(userId).get(itemId));
        }
        if (m.isEmpty()) {
            map.remove(itemId);
        }
        amountByUser.get(userId).remove(itemId);
    }

    public int getHighestBidder(int itemId) {
        if (!map.containsKey(itemId)) {
            return -1;
        }

        return map.get(itemId).firstEntry().getValue().getFirst();
    }
}
