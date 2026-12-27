package ru.example;


/*
public class Trie {

    Trie[] children;
    boolean isWord;

    public void insert(String word) {
        Trie current = this;
        for (int i = 0; i < word.length(); i++) {
            int index = word.charAt(i) - 'a';
            if (current.children == null) {
                current.children = new Trie[26];
            }
            if (current.children[index] == null) {
                current.children[index] = new Trie();
            }
            current = current.children[index];
        }
        current.isWord = true;
    }
    public boolean search(String word) {
        Trie lastTrie = findLastTrie(word);
        return lastTrie != null && lastTrie.isWord;
    }

    public boolean startsWith(String prefix) {
        return findLastTrie(prefix) != null;
    }

    private Trie findLastTrie(String str) {
        Trie current = this;
        for (int i = 0; i < str.length(); i++) {
            int index = str.charAt(i) - 'a';
            if (current.children == null || current.children[index] == null) {
                return null;
            }
            current = current.children[index];
        }
        return current;
    }

}*/
