package ru.example;

import java.util.*;

public class Twitter {

    private final Map<Integer, Set<Integer>> subscribesByUser;
    private final Map<Integer, List<PostInfo>> postsByUser;

    private int time = 1;

    public Twitter() {
        subscribesByUser = new HashMap<>();
        postsByUser = new HashMap<>();
    }

    public void postTweet(int userId, int tweetId) {
        postsByUser.computeIfAbsent(userId, (_) -> new ArrayList<>());
        postsByUser.get(userId).add(new PostInfo(tweetId, time++));
    }

    public List<Integer> getNewsFeed(int userId) {
        PriorityQueue<PostInfo> queue = new PriorityQueue<>((post1, post2) -> Integer.compare(post2.time, post1.time));
        if (postsByUser.containsKey(userId)) {
            queue.addAll(postsByUser.getOrDefault(userId, new ArrayList<>()));
        }
        for (int followee : subscribesByUser.getOrDefault(userId, new HashSet<>())) {
            queue.addAll(postsByUser.getOrDefault(followee, new ArrayList<>()));
        }
        List<Integer> result = new ArrayList<>();
        while (!queue.isEmpty() && queue.size() < 10) {
            result.add(queue.poll().tweetId);
        }
        return result;
    }

    public void follow(int followerId, int followeeId) {
        if (followerId == followeeId) {
            return;
        }

        subscribesByUser.computeIfAbsent(followerId, (_) -> new HashSet<>());
        subscribesByUser.get(followerId).add(followeeId);
    }

    public void unfollow(int followerId, int followeeId) {
        if (!subscribesByUser.containsKey(followerId)) {
            return;
        }

        subscribesByUser.get(followerId).remove(followeeId);
        if (subscribesByUser.get(followerId).isEmpty()) {
            subscribesByUser.remove(followerId);
        }
    }

    public static class PostInfo {
        int tweetId;
        int time;

        public PostInfo(int tweetId, int time) {
            this.tweetId = tweetId;
            this.time = time;
        }
    }
}
