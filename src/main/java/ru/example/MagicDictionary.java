package ru.example;

public class MagicDictionary {

    private final Trie root = new Trie();

    public MagicDictionary() {}

    public void buildDict(String[] dictionary) {
        for (String dict : dictionary) {
            root.insert(dict);
        }
    }

    public boolean search(String searchWord) {
        return searchProcess(root, searchWord, 0, 1);
    }

    private boolean searchProcess(Trie current, String searchWord, int pos, int attempt) {
        if (attempt < 0) {
            return false;
        }
        if (pos == searchWord.length()) {
            return current.isWord && attempt == 0;
        }
        int index = searchWord.charAt(pos) - 'a';
        if (current != null && current.children != null && searchProcess(current.children[index], searchWord, pos + 1, attempt)) {
            return true;
        }
        if (attempt > 0) {
            for (int i = 0; i < 26; i++) {
                if (current != null && current.children != null && current.children[i] != null && i != index && searchProcess(current.children[i], searchWord, pos + 1, attempt - 1)) {
                    return true;
                }
            }
        }

        return false;
    }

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
    }
}
