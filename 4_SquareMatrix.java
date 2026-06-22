
/*
Given a square matrix of nxn size, find the multiplication of primary and secondary diagonals such that center element which is present in both diagonals cannot be multiplied twice
*/
import java.util.*;
import java.io.*;

class Solution {
    private static int multiplicationOfDiagonals(int[][] arr) {
        int ans = 1;
        int n = arr.length;

        Set<int[]> set = new HashSet<>();

        for (int i = 0; i < n; i++) {
            set.add(new int[] { i, i });
            set.add(new int[] { i, n - i - 1 });
        }

        for (int[] keyArr : set) {
            ans *= arr[keyArr[0]][keyArr[1]];
        }

        return ans;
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

        Scanner scn = new Scanner(System.in);
        int n = scn.nextInt();
        int[][] arr = new int[n][n];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                arr[i][j] = scn.nextInt();
            }
        }

        scn.close();
        System.out.println(multiplicationOfDiagonals(arr));
    }
}