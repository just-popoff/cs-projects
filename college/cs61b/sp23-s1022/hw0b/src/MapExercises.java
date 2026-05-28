import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class MapExercises {
    /** Returns a map from every lower case letter to the number corresponding to that letter, where 'a' is
     * 1, 'b' is 2, 'c' is 3, ..., 'z' is 26.
     */


    /*
    @source https://www.programiz.com/java-programming/examples/display-alphabets
    I was looking for a quicker way to go through the alphabet using a for loop and referenced their for loop declaration
     */
    public static Map<Character, Integer> letterToNum() {
        int counter = 1;
        Map<Character, Integer> alphabetMap = new TreeMap<>();
        for (char c = 'a'; c <= 'z'; c++, counter++) {
            alphabetMap.put(c, counter);
        }
        return alphabetMap;
    }

    /** Returns a map from the integers in the list to their squares. For example, if the input list
     *  is [1, 3, 6, 7], the returned map goes from 1 to 1, 3 to 9, 6 to 36, and 7 to 49.
     */
    public static Map<Integer, Integer> squares(List<Integer> nums) {
        Map<Integer, Integer> squaresMap = new TreeMap<>();
        for (int num : nums) { squaresMap.put(num, (int)Math.pow(num, 2)); }
        return squaresMap;
    }

    /** Returns a map of the counts of all words that appear in a list of words. */
    public static Map<String, Integer> countWords(List<String> words) {
        Map<String, Integer> wordsMap = new HashMap<>();
        for (String word : words) {
            if (!wordsMap.containsKey(word)) { wordsMap.put(word, 1); }
            else { wordsMap.put(word, wordsMap.get(word) + 1); }
        }
        return wordsMap;
    }
}
