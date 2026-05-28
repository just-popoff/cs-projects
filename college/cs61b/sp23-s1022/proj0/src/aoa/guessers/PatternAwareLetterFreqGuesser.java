package aoa.guessers;

import aoa.utils.FileUtils;

import java.util.*;

public class PatternAwareLetterFreqGuesser implements Guesser {
    private final List<String> words;

    public PatternAwareLetterFreqGuesser(String dictionaryFile) {
        words = FileUtils.readWords(dictionaryFile);
    }

    public Map<Integer, Character> getPatternMap(String pattern) {
        Map<Integer, Character> patternMap = new TreeMap<>();
        for (int i = 0; i < pattern.length(); i++) {
            if (pattern.charAt(i) != '-') patternMap.put(i, pattern.charAt(i));
        }
        return patternMap;
    }

    public List<String> limitWords(Map<Integer, Character> patternMap, int patternLength) {
        List<String> limitedWords = new ArrayList<>();
        for (String word : words) {
            Map<Integer, Boolean> patternBoolMap = new HashMap<>();
            for (int key : patternMap.keySet()) {
                patternBoolMap.put(key, false);
                if (word.length() == patternLength && word.charAt(key) == patternMap.get(key)) patternBoolMap.put(key, true);
            }
            if (!patternBoolMap.containsValue(false)) limitedWords.add(word);
        }
        return limitedWords;
    }

    public Map<Character, Integer> getFreqMap() {
        Map<Character, Integer> patternFreqMap = new TreeMap<>();
        for (String word : words) {
            for (int i = 0; i < word.length(); i++) {
                char letter = word.charAt(i);
                if (!patternFreqMap.containsKey(word.charAt(i))) patternFreqMap.put(letter, 1);
                else patternFreqMap.put(letter, patternFreqMap.get(letter) + 1);
            }
        }
        return patternFreqMap;
    }

    public Map<Character, Integer> getPatternFreqMap(String pattern, List<Character> guesses) {
        Map<Character, Integer> patternFreqMap = new TreeMap<>();
        List<String> limitedWords = limitWords(getPatternMap(pattern), pattern.length());
        for (String word : limitedWords) {
            for (int i = 0; i < word.length(); i++) {
                char letter = word.charAt(i);
                if (!patternFreqMap.containsKey(word.charAt(i)) && !guesses.contains(word.charAt(i))) patternFreqMap.put(letter, 1);
                else if(!patternFreqMap.containsKey(word.charAt(i)) && guesses.contains(word.charAt(i))) continue;
                else patternFreqMap.put(letter, patternFreqMap.get(letter) + 1);
            }
        }
        return patternFreqMap;

    }

    @Override
    /** Returns the most common letter in the set of valid words based on the current
     *  PATTERN. */
    public char getGuess(String pattern, List<Character> guesses) {
        int maxValue = 0;
        char maxGuess = '?';
        Map<Character, Integer> patternFreqMap;
        if (guesses.isEmpty()) patternFreqMap = getFreqMap();
        else patternFreqMap = getPatternFreqMap(pattern, guesses);
        if (patternFreqMap.isEmpty()) return maxGuess;
        for (char key : patternFreqMap.keySet()) {
            if (patternFreqMap.get(key) > maxValue) {
                maxValue = patternFreqMap.get(key);
                maxGuess = key;
            }
        }
        return maxGuess;
    }

    public static void main(String[] args) {
        PatternAwareLetterFreqGuesser palfg = new PatternAwareLetterFreqGuesser("data/example.txt");
        System.out.println(palfg.getGuess("-e--", List.of('e')));
    }
}