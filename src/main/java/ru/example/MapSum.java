package ru.example;

import java.util.HashMap;
import java.util.Map;

public class MapSum {

    private final Trie trie = new Trie();
    private final Map<String, Integer> map = new HashMap<>();

    public MapSum() {}

    public void insert(String key, int val) {
        if (map.containsKey(key)) {
            trie.insert(key, val - map.get(key));
        } else {
            trie.insert(key, val);
        }

        map.put(key, val);
    }

    public int sum(String prefix) {
        return trie.search(prefix);
    }

    public static class Trie {
        Trie[] children;
        int value;
        boolean isWord;

        public void insert(String word, int value) {
            Trie current = this;
            for (int i = 0; i < word.length(); i++) {
                int index = word.charAt(i) - 'a';
                if (current.children == null) {
                    current.children = new Trie[26];
                }
                if (current.children[index] == null) {
                    current.children[index] = new Trie();
                }
                current.children[index].value += value;
                current = current.children[index];
            }
            current.isWord = true;
        }
        public int search(String word) {
            Trie current = this;
            int result = Integer.MAX_VALUE;
            for (int i = 0; i < word.length(); i++) {
                int index = word.charAt(i) - 'a';
                if (current.children == null || current.children[index] == null) {
                    return 0;
                }
                result = Math.min(result, current.children[index].value);
                current = current.children[index];
            }
            return result;
        }
    }
}