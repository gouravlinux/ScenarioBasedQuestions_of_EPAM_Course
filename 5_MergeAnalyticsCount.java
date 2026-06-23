/*
Merge Analytics Counts

Problem Statement

Two analytics systems emit per-key counts independently (e.g., page views per URL, events per features flag).

At the end of the hour, you must consolidate both snapshots into single report.

Your Task:

    Given two lists of (key, count) pairs.
    Combine counts for the same key (sum them).
    Return totals for all keys with non-zero final count.
    Output in the lexicographic order of key.

Keys may repeat within the same list; treat each list as multiset of pairs and sum all occurrences.

If all totals zero, print EMPTY.

Constraints:

    0 <= A, B <=2*105
    Keys are ASCII strings (length <= 100)
    -10^9 <= count < 10^9
    Your program time complexity should be O (A+B+ K log K) where K = number of distinct keys
    Space Complexity: O(K)

Examples

Input:
System A: (“home”, 100), (“about”, 20), (“home”, 50) System B: (“home”, 10), (“pricing”, 5)

Output:
about 20 home 160 pricing 5

Input:
System A: (“a”, 5), (“a”, -3) System B: (“a”, -2)

Output:
EMPTY // since 5-3-2 = 0
*/

import java.util.*;
import java.io.*;

class MergeAnalyticsCount {
    public static void main(String[] args) {
        try {
            File inputFile = new File("input.txt");
            File outputFile = new File("output.txt");

            if (inputFile.exists()) {
                System.setIn(new FileInputStream(inputFile));
            }

            if (outputFile.exists()) {
                System.setOut((new PrintStream(new FileOutputStream(outputFile))));
            }
        } catch (Exception e) {
            System.err.println("Error setting up input/output streams.");
        }

        Scanner scn = new Scanner(System.in);
        int A = scn.nextInt();

        Map<String, Long> map = new TreeMap<>();

        while (A-- > 0) {
            String key = scn.next();
            Long count = scn.nextLong();
            map.put(key, count + map.getOrDefault(key, 0L));
        }

        int B = scn.nextInt();

        while (B-- > 0) {
            String key = scn.next();
            Long count = scn.nextLong();
            map.put(key, count + map.getOrDefault(key, 0L));
        }

        boolean allZeroes = true;
        for (String key : map.keySet()) {
            if (map.get(key) != 0) {
                allZeroes = false;
                break;
            }

        }

        if (allZeroes) {
            System.out.println("EMPTY");
            return;
        }

        for (String key : map.keySet()) {
            System.out.println(key + ' ' + map.get(key));
        }

    }
}