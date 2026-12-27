package ru.example;

public class WordDictionary {

    private final Trie root = new Trie();

    public static class Trie {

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
            return searchProcess(word, this, 0);
        }

        private boolean searchProcess(String word, Trie current, int pos) {
            if (pos == word.length()) {
                return current.isWord;
            }
            if (word.charAt(pos) == '.') {
                for (int index = 0; index < 26; index++) {
                    if (current == null || current.children == null || current.children[index] == null) {
                        continue;
                    }
                    if (searchProcess(word, current.children[index], pos + 1)) {
                        return true;
                    }
                }
            } else {
                int index = word.charAt(pos) - 'a';
                if (current.children == null || current.children[index] == null) {
                    return false;
                }
                return searchProcess(word, current.children[index], pos + 1);
            }
            return false;
        }
    }

    public WordDictionary() {}

    public void addWord(String word) {
        root.insert(word);
    }

    public boolean search(String word) {
        return root.search(word);
    }
}