/*
Group Jumbled Product Labels
Problem Statement
Your catalog ingests product labels from different vendors. Some labels are the same, but letters arrive in jumbled order (e.g., "eat", "tea", "ate"). You need to group labels that are anagrams of each other to clean up the catalog.
Given N strings (labels), group all labels that are anagrams. Treat letters case-insensitively ("Eat" and "tea" are the same group). Output each group in lexicographic order, and output groups sorted by their first element.
Assume labels contain only alphabetic characters [A-Za-z] (no spaces).
Constraints
•	0 ≤ N ≤ 2 * 105
•	1 ≤ |si| ≤ 100
•	Total characters ≤ 2 * 107 
Sample Input 1:
6
eat
tea
tan
ate
nat
bat

Output:
ate eat tea
bat
nat tan

Sample Input 2:
5
Listen
Silent
enlist
Apple
papel

Output:
apple papel
enlist listen silent

*/
import java.util.*;
import java.io.*;

class GroupProductLabels {
    private static String anagram(String word){
        char[] arr = word.toCharArray();
        Arrays.sort(arr);
        return new String(arr);
    }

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
        
        Scanner scanner = new Scanner(System.in);

        int N = scanner.nextInt(); // no. of words
        
        Map<String, List<String>> anagramMap = new HashMap<>();

        while (N-- > 0) {
            String word = scanner.next();

            word = word.toLowerCase();

            String sortedWord = anagram(word);

            if(!anagramMap.containsKey(sortedWord)){
                anagramMap.put(sortedWord, new ArrayList<>());
            }
            anagramMap.get(sortedWord).add(word);
        }

        List<String> wordsList = new ArrayList<>(); // contains every anagram's first word(in sorted fashion)

        for(String keyWord : anagramMap.keySet()){
            Collections.sort(anagramMap.get(keyWord));
            wordsList.add(anagramMap.get(keyWord).get(0));
        }

        Collections.sort(wordsList);

        for(String word : wordsList){
            String sortedWord = anagram(word);
            for(String allWords : anagramMap.get(sortedWord)){
                System.out.print(allWords + ' ');
            }
            System.out.println();
        }

        scanner.close();
    }
}
