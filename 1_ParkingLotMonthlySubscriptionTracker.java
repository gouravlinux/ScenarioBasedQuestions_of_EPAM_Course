
/*
Problem Statement

A gated apartment community operates a smart parking lot.

Residents who subscribe to monthly parking receive a fixed number of allowed entries per month. Non-subscribers pay per entry.

The security system stores every parking entry as a singly linked list, in the order they occurred:

vehicleNumber (string)

timestamp (integer — increasing)

Each vehicle has subscription details stored separately:

subscriptionMap:

vehicleNumber → allowedEntriesPerMonth (integer)

Your task is to analyze that month’s parking activity and determine which subscribed vehicles exceeded their allowed quota.

Outputs only the vehicle numbers that exceeded their limit, Ordered by the number of extra entries (descending); If tie → sort alphabetically


Input Format:

E // number of entry logs

vehicleNumber timestamp // repeated E times

S // number of subscribed vehicles

vehicleNumber allowedEntries // repeated S times

Example:

Input:

8. //stores in linked list

AP09AB1234 1

AP09AB1234 5

TS10GH5678 8

TS10GH5678 12

AP09AB1234 14

TS10GH5678 18

KA01AZ0099 20

AP09AB1234 22

3 //stored in Map

AP09AB1234 2

TS10GH5678 3

KA01AZ0099 5

Output:

AP09AB1234 2
*/
import java.util.*;
import java.io.*;

class EntryList {
	// making a singly-linked list for storing [vehicleNo, timestamp]
	String vehicleNum;
	int timeStamp;
	EntryList next; // auto-initialized to null

	// constructor
	public EntryList(String vehicleNum, int timeStamp) {
		this.vehicleNum = vehicleNum;
		this.timeStamp = timeStamp;
	}

	public EntryList() {
		// Java sets vehicleNum to null and timeStamp to 0 automatically
	}
}

class VehicleEntrySystem {

	public static List<String> find(EntryList EntryLogsList, Map<String, Integer> subscriptionMap) {

		List<String> vehicleList = new ArrayList<>();

		EntryList dummy = EntryLogsList;

		Set<String> set = new HashSet<>();

		while (dummy != null) {
			if (subscriptionMap.containsKey(dummy.vehicleNum)) {
				subscriptionMap.put(dummy.vehicleNum, subscriptionMap.get(dummy.vehicleNum) - 1);
				if (subscriptionMap.get(dummy.vehicleNum) < 0) {
					set.add(dummy.vehicleNum);
				}
			}
			dummy = dummy.next;
		}

		for (String str : set) {
			vehicleList.add(str);
		}

		Collections.sort(vehicleList, (a, b) -> {
			if (!subscriptionMap.get(a).equals(subscriptionMap.get(b))) {
				return Integer.compare(subscriptionMap.get(a), subscriptionMap.get(b)); // sort in descending value(as
																						// values are in negative,
																						// actually sort them in
																						// ascending value)
			} else {
				return a.compareTo(b);
			}
		});

		return vehicleList;
	}

	public static void main(String[] args) {

		try {
			// If running locally, route standard IO to files
			if (System.getProperty("ONLINE_JUDGE") == null) {
				File inputFile = new File("input.txt");
				File outputFile = new File("output.txt");

				if (inputFile.exists()) {
					System.setIn(new FileInputStream(inputFile));
				}
				if (outputFile.exists()) {
					System.setOut(new PrintStream(new FileOutputStream(outputFile)));
				}
			}
		} catch (Exception e) {
			System.err.println("Error setting up input/output streams.");
		}

		Scanner scanner = new Scanner(System.in);
		int E = scanner.nextInt(); // no. of logs

		EntryList head = new EntryList();
		EntryList dummy = head;
		// E logs
		while (E-- > 0) {
			String vehicleNum = scanner.next();
			int timeStamp = scanner.nextInt();
			dummy.next = new EntryList(vehicleNum, timeStamp);
			dummy = dummy.next;
		}

		int S = scanner.nextInt(); // no. of subscribed vehicles

		Map<String, Integer> subscriptionMap = new HashMap<>();

		while (S-- > 0) {
			String vehicleNum = scanner.next();
			int allowedEntriesPerMonth = scanner.nextInt();

			subscriptionMap.put(vehicleNum, allowedEntriesPerMonth);
		}

		scanner.close();

		List<String> listOfVehicles = find(head.next, subscriptionMap);

		for (String str : listOfVehicles) {
			System.out.println(str + ' ' + (-subscriptionMap.get(str)));
		}

	}
}
