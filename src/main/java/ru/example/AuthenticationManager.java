package ru.example;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;

public class AuthenticationManager {

    private final int timeToLive;
    private final Queue<Pair> queue = new LinkedList<>();
    private final Map<String, Integer> timeByToken = new HashMap<>();

    public AuthenticationManager(int timeToLive) {
        this.timeToLive = timeToLive;
    }

    public void generate(String tokenId, int currentTime) {
        timeByToken.put(tokenId, timeByToken.getOrDefault(tokenId, 0) + 1);
        queue.add(new Pair(tokenId, currentTime));
        removeExpiredTokens(currentTime);
    }

    public void renew(String tokenId, int currentTime) {
        removeExpiredTokens(currentTime);
        if (timeByToken.containsKey(tokenId)) {
            generate(tokenId, currentTime);
        }
    }

    private void removeExpiredTokens(int currentTime) {
        while (!queue.isEmpty() && queue.peek().currentTime + timeToLive <= currentTime) {
            Pair pair = queue.peek();
            queue.poll();
            timeByToken.put(pair.tokenId, timeByToken.getOrDefault(pair.tokenId, 1) - 1);

            if (timeByToken.get(pair.tokenId) == 0) {
                timeByToken.remove(pair.tokenId);
            }
        }
    }

    public int countUnexpiredTokens(int currentTime) {
        removeExpiredTokens(currentTime);
        return timeByToken.size();
    }

    public record Pair(String tokenId, int currentTime) {}
}