import java.util.HashMap;
import java.util.Map;

public class StringOperations {

    public static void main(String[] args) {
        String str1 = "madam";
        String str2 = "listen";
        String str3 = "silent";
        String sentence = "The quick brown fox jumps over the lazy dog";

        // 1. Check if a string is a palindrome
        System.out.println("Is \"" + str1 + "\" a palindrome? " + isPalindrome(str1));

        // 2. Count the number of vowels in a string
        System.out.println("Number of vowels in \"" + str1 + "\": " + countVowels(str1));

        // 3. Find the frequency of characters in a string
        System.out.println("Character frequency in \"" + str1 + "\": " + characterFrequency(str1));

        // 4. Check if two strings are anagrams
        System.out.println("\"" + str2 + "\" and \"" + str3 + "\" are anagrams? " + areAnagrams(str2, str3));

        // 5. Find the longest word in a sentence
        System.out.println("Longest word in the sentence: " + findLongestWord(sentence));
    }

    // Method to check palindrome
    public static boolean isPalindrome(String s) {
        String cleaned = s.replaceAll("\\s+", "").toLowerCase(); // remove spaces and lowercase
        String reversed = new StringBuilder(cleaned).reverse().toString();
        return cleaned.equals(reversed);
    }

    // Method to count vowels
    public static int countVowels(String s) {
        int count = 0;
        String vowels = "aeiouAEIOU";
        for (char ch : s.toCharArray()) {
            if (vowels.indexOf(ch) != -1) {
                count++;
            }
        }
        return count;
    }

    // Method to find character frequency
    public static Map<Character, Integer> characterFrequency(String s) {
        Map<Character, Integer> freqMap = new HashMap<>();
        for (char ch : s.toCharArray()) {
            freqMap.put(ch, freqMap.getOrDefault(ch, 0) + 1);
        }
        return freqMap;
    }

    // Method to check if two strings are anagrams
    public static boolean areAnagrams(String s1, String s2) {
        String arr1 = s1.replaceAll("\\s+", "").toLowerCase();
        String arr2 = s2.replaceAll("\\s+", "").toLowerCase();

        if (arr1.length() != arr2.length()) {
            return false;
        }

        char[] ch1 = arr1.toCharArray();
        char[] ch2 = arr2.toCharArray();

        java.util.Arrays.sort(ch1);
        java.util.Arrays.sort(ch2);

        return java.util.Arrays.equals(ch1, ch2);
    }

    // Method to find the longest word in a sentence
    public static String findLongestWord(String sentence) {
        String[] words = sentence.split("\\s+");
        String longest = "";
        for (String word : words) {
            if (word.length() > longest.length()) {
                longest = word;
            }
        }
        return longest;
    }
}