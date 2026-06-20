/*
Customer Support Ticket Prioritizer
Problem Statement
A software company receives customer support tickets throughout the day.
Each ticket contains:
· a customer ID (string)
· a severity score (integer, 1 = low priority, 5 = highest priority)
However:
· A customer may generate multiple tickets, and solving tickets per customer together is more efficient.
· The support system wants to group tickets by customer, and process customers based on their highest severity among all their tickets.
· If two customers have same priority, they should be served lexicographical order of customer name.
Input Format
N

customerId_1 severity_1

customerId_2 severity_2

...

customerId_N severity_N
Output Format
Customer IDs sorted by priority
Constraints
1 ≤ N ≤ 105

Severity ∈ [1, 5]
Example:

Input:
7
alice 3
bob 5
alice 4
david 1
charlie 5
bob 2
charlie 3

Output:
bob
charlie
alice
david
*/

import java.io.*;
import java.util.*;

class TicketingSystem {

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

        int N = scanner.nextInt(); // no. of tickets raised

        // store the highest severity of each customer
        Map<String, Integer> custSeverityMap = new HashMap<>();

        while (N-- > 0) {
            String custId = scanner.next();
            int severity = scanner.nextInt();
            custSeverityMap.put(custId, Math.max(custSeverityMap.getOrDefault(custId, 0), severity));
        }

        scanner.close();

        // max Heap acc. to severity
        PriorityQueue<String> maxHeap = new PriorityQueue<>((a, b) -> {
            int severity_of_a = custSeverityMap.get(a);
            int severity_of_b = custSeverityMap.get(b);
            if (severity_of_a == severity_of_b) {
                return a.compareTo(b);
            } else {
                // severities not same
                return Integer.compare(severity_of_b, severity_of_a);
            }
        });

        for(String str: custSeverityMap.keySet()){
            maxHeap.add(str);
        }

        // printing the customer names
        while (maxHeap.size() > 0) {
            System.out.println(maxHeap.poll());
        }
    }
}