
import java.util.*;

public class HashMapX {
    public static void main(String[] args) {

        HashMapSolution h = new HashMapSolution();

        int[] arr = {1, 2, 5, 3, 4, 4, 6, 2, 5, 7};

        System.out.println("Array Hashing:");
        h.numHashing(arr, 12);

        System.out.println("\nCharacter Hashing:");
        String s = "hello";
        h.charHashing(s);

        System.out.println("\nUnordered Map:");
        h.unorderedMap(arr, arr.length);

        System.out.println("\nOrdered Map:");
        h.orderedMap(arr, arr.length);

        System.out.println("\nMinMax Frequency:");
        h.minMaxElement(arr, arr.length);
    }
}

class HashMapSolution {

    /*
     * 1. ARRAY HASHING (INTEGER FREQUENCY)
     *
     * TC: O(n + m)
     * SC: O(m)
     *
     * n = number of array elements
     * m = maximum possible value + 1
     *
     * WHY USE IT?
     * - Direct indexing makes frequency lookup very fast.
     * - Useful when values are within a small, known range.
     *
     * PROS:
     * - O(1) frequency update and lookup.
     * - Simple implementation.
     * - No hashing overhead.
     *
     * CONS:
     * - Requires a known, limited range.
     * - Wastes memory if the range is very large.
     * - Cannot directly handle negative values.
     */

    public void numHashing(int[] arr, int n) {

        int hash[] = new int[n + 1];

        for (int i = 0; i < arr.length; i++) {
            hash[arr[i]]++;
        }

        for (int num : hash) {
            System.out.print(num + " ");
        }

        System.out.println();

        for (int i = 0; i < hash.length; i++) {
            System.out.println("Num: " + i + ", freq: " + hash[i]);
        }
    }


    /*
     * 2. CHARACTER HASHING
     *
     * TC: O(n + 26) = O(n)
     * SC: O(26) = O(1)
     *
     * WHY USE IT?
     * - Counts occurrences of lowercase English letters.
     * - Useful in anagram, duplicate character and string problems.
     *
     * PROS:
     * - Very fast.
     * - Fixed and small memory requirement.
     *
     * CONS:
     * - This implementation supports only lowercase a-z.
     * - Requires a different approach for uppercase, Unicode, etc.
     */

    public void charHashing(String c) {

        int hash[] = new int[26];

        for (int i = 0; i < c.length(); i++) {
            hash[c.charAt(i) - 'a']++;
        }

        // Print each character only once.
        for (int i = 0; i < 26; i++) {

            if (hash[i] > 0) {
                System.out.println((char) (i + 'a') + ": " + hash[i]);
            }
        }
    }


    /*
     * 3. UNORDERED HASHMAP
     *
     * TC: O(n) average
     * SC: O(k)
     *
     * n = number of elements
     * k = number of distinct elements
     *
     * WHY USE IT?
     * - When values are large, negative or unknown.
     * - Stores only the elements that actually occur.
     *
     * PROS:
     * - Average O(1) insertion, deletion and lookup.
     * - No need to know the value range beforehand.
     * - Memory-efficient for sparse value ranges.
     *
     * CONS:
     * - Does not guarantee insertion or sorted order.
     * - Worst-case operations can be O(n).
     */

    public void unorderedMap(int[] arr, int n) {

        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < n; i++) {

            int num = arr[i];

            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {

            System.out.println(
                "Num: " + entry.getKey() +
                ", freq: " + entry.getValue()
            );
        }
    }


    /*
     * 4. ORDERED MAP (TREEMAP)
     *
     * TC: O(n log k)
     * SC: O(k)
     *
     * n = number of elements
     * k = number of distinct elements
     *
     * WHY USE IT?
     * - When keys need to be stored in sorted order.
     * - Useful when we need minimum/maximum keys,
     *   range queries or sorted traversal.
     *
     * PROS:
     * - Keys are automatically sorted.
     * - O(log k) insertion, deletion and lookup.
     * - Supports firstKey(), lastKey(), etc.
     *
     * CONS:
     * - Slower than HashMap for average insertion
     *   and lookup.
     * - Requires more overhead because it uses
     *   a balanced tree.
     */

    public void orderedMap(int[] arr, int n) {

        TreeMap<Integer, Integer> map = new TreeMap<>();

        for (int i = 0; i < n; i++) {

            int num = arr[i];

            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {

            System.out.println(
                "Num: " + entry.getKey() +
                ", freq: " + entry.getValue()
            );
        }
    }


    /*
     * 5. MINIMUM AND MAXIMUM FREQUENCY ELEMENT
     *
     * TC: O(n + k) average = O(n)
     * SC: O(k)
     *
     * WHY USE IT?
     * - Finds the element occurring least and most often.
     * - Useful in frequency-based DSA problems.
     *
     * NOTE:
     * - If multiple elements have the same frequency,
     *   this code returns one of them.
     * - HashMap does not guarantee which tied element
     *   will be encountered first.
     */

    public void minMaxElement(int[] arr, int n) {

        HashMap<Integer, Integer> map = new HashMap<>();

        // Step 1: Calculate frequency.
        for (int i = 0; i < n; i++) {

            int num = arr[i];

            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        int minElement = -1;
        int maxElement = -1;

        int minFreq = Integer.MAX_VALUE;
        int maxFreq = Integer.MIN_VALUE;

        // Step 2: Find minimum and maximum frequency.
        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {

            int freq = entry.getValue();
            int el = entry.getKey();

            if (freq < minFreq) {
                minFreq = freq;
                minElement = el;
            }

            if (freq > maxFreq) {
                maxFreq = freq;
                maxElement = el;
            }
        }

        System.out.println(
            "Max Element: " + maxElement +
            ", Max freq: " + maxFreq
        );

        System.out.println(
            "Min Element: " + minElement +
            ", Min freq: " + minFreq
        );
    }
}
