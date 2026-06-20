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
class VehicleEntrySystem {
	public static void main(String[] args) {
		System.out.println("Hello world");
	}
}
