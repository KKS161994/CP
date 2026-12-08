import java.util.*;

/***
 * - It occurs within 60 minutes (inclusive) of another transaction with the
 * same name but in a different city.
 * 
 * 1. Invalid Transactions — LC 1169
 * LeetCode
 * 
 * A transaction is possibly invalid if:
 * - The amount exceeds $1,000.
 * - It occurs within 60 minutes (inclusive) of another transaction with the
 * same name but in a different city.
 * Each transaction is represented as:
 * name,time,amount,city
 * 
 * 
 * Given an array of transactions, return all possibly invalid transactions in
 * any order.
 * Examples
 * Input:
 * ["alice,20,800,mtv","alice,50,100,beijing"]
 * 
 * Output:
 * ["alice,20,800,mtv","alice,50,100,beijing"]
 * 
 * 
 * Input:
 * ["alice,20,800,mtv","alice,50,1200,mtv"]
 * 
 * Output:
 * ["alice,50,1200,mtv"]
 * 
 * 
 * Constraints
 * - 1 ≤ transactions.length ≤ 1000
 * - Names and cities contain lowercase English letters.
 * - Name and city lengths range from 1 to 10.
 * - 0 ≤ time ≤ 1000
 * - 0 ≤ amount ≤ 2000
 * - Every transaction follows the specified format.
 * 
 * 
 * What about same city in 60 minutes.
 * 
 * Are we considering name to be case sensitive
 * Are money going to be integer can be decimal as well
 * Hoe much total minutes in day
 * 
 * Your question Interviewer response
 * Are names case-sensitive? Yes. However, all names and cities contain
 * lowercase English letters only.
 * Can the amount be decimal? No. Amounts are integers ranging from 0 to 2000,
 * inclusive.
 * How many minutes are there in a day? 1440 minutes. However, for this problem,
 * transaction timestamps range from 0 to 1000, inclusive. No midnight rollover
 * needs to be considered.
 * Will input be in crasing order of timestamp : No
 * Time complexity will be O(people) * O(1000)
 * 
 * What we could have done better is if one transaction becomes invalid for
 * given time
 * 
 */
public class InvalidTransactions {

    public List<String> invalidTransactions(
            String[] transactions) {
        List<String> result = new ArrayList<>();

        Map<String, Map<Integer, Set<String>>> transactionTiming = new HashMap<>();
        for (String transaction : transactions) {
            // * name,time,amount,city
            String[] attributes = transaction.split(",");
            String name = attributes[0];
            int time = money(attributes[1]);
            String city = attributes[3];
            Map<Integer, Set<String>> timeToCities = transactionTiming.computeIfAbsent(name,
                    k -> getMap());

            timeToCities.computeIfAbsent(time,k->new HashSet<>()).add(city);
        }

        for (String transaction : transactions) {
            // * name,time,amount,city
            String[] attributes = transaction.split(",");
            String name = attributes[0];
            int time = money(attributes[1]);
            int money = money(attributes[2]);
            String city = attributes[3];
            if (money > 1000) {
                result.add(transaction);
                continue;
            }
            Map<Integer, Set<String>> timeToCities = transactionTiming.get(name);
            if(!validate(city, time, timeToCities)){
                result.add(transaction);
            }
        }

        return result;
    }

    boolean validate(String city, int time, Map<Integer, Set<String>> timeToCities) {
        int beginTime = Math.max(0, time - 60);
        int endTime = Math.min(1000, time + 60);
        int index;

        for (index = beginTime; index <= endTime; index++) {

            if (timeToCities.containsKey(index)) {
                Set<String> citiesAtTimes = timeToCities.get(index);
                if (citiesAtTimes.size() == 1 && citiesAtTimes.contains(city)) {
                    continue;

                }
                return false;
            }
        }
        return true;
    }

    Map<Integer, Set<String>> getMap() {
        return new HashMap<Integer, Set<String>>();
    }

    int money(String amount) {
        return Integer.parseInt(amount);
    }

    public static void main(String[] args) {
        InvalidTransactions sol = new InvalidTransactions();

        System.out.println(sol.invalidTransactions(
                new String[] {
                        "alice,20,800,mtv",
                        "alice,50,100,beijing"
                }));
        // Both transactions

        System.out.println(sol.invalidTransactions(
                new String[] {
                        "alice,20,800,mtv",
                        "alice,50,1200,mtv"
                }));
        // ["alice,50,1200,mtv"]

        System.out.println(sol.invalidTransactions(
                new String[] {
                        "alice,20,800,mtv",
                        "bob,50,1200,mtv"
                }));
        // ["bob,50,1200,mtv"]

        System.out.println(sol.invalidTransactions(
                new String[] {
                        "alice,20,800,mtv",
                        "alice,80,100,beijing"
                }));
        // Both transactions

        System.out.println(sol.invalidTransactions(
                new String[] {
                        "alice,20,800,mtv",
                        "alice,81,100,beijing"
                }));
        // []

        System.out.println(sol.invalidTransactions(
                new String[] { "alice,20,1000,mtv" }));
        // []

        System.out.println(sol.invalidTransactions(
                new String[] { "alice,20,1001,mtv" }));
        // ["alice,20,1001,mtv"]

        System.out.println(sol.invalidTransactions(
                new String[] {
                        "alice,100,200,mtv",
                        "alice,20,300,beijing",
                        "alice,60,400,london"
                }));
        // All three transactions
    }
}