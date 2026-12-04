
import java.util.*;

public class MergeEmail {

    Map<String, Integer> emailToId;
    Map<Integer, Integer> parent;

    MergeEmail() {
        emailToId = new HashMap<>();
        parent = new HashMap<>();
    }

    int findRoot(int id) {

        int root = id;

        // Find the ultimate parent.
        while (parent.containsKey(root)) {
            root = parent.get(root);
        }

        // Compress the entire path.
        while (id != root) {
            int next = parent.get(id);
            parent.put(id, root);
            id = next;
        }

        return root;
    }

    // Always two email wil be sent
    void union(String email, int id) {
        int rootA = findRoot(emailToId.get(email));
        int rootB = findRoot(id);

        if (rootA == rootB) {
            return;
        }

        if (rootA < rootB) {
            parent.put(rootB, rootA);
        } else {
            parent.put(rootA, rootB);
        }

    }

    int findv2(String email) {

        int output = DSU.get(email);
        String outputStr = output + "";
        while (DSU.containsKey(outputStr)) {

            output = DSU.get(outputStr);
            outputStr = output + "";
        }
        return output;
    }

    public List<List<String>> accountsMerge(
            List<List<String>> accounts) {
        /**
         * Traverse through list of acocunts
         * Create a map of id to {list of account}
         * Just one thing for every list
         * Traverse through every email
         * and see if already present update
         * 
         * For every list create an id
         * 
         * Now go trhough every elemtn
         * And soon as we find an
         * 
         */

        int index, id = 0, counter = 0, tempCount;
        String email;
        // List<List<String>> results = new ArrayList<>();
        Map<Integer, Set<String>> result = new HashMap<>();
        for (List<String> account : accounts) {
            for (index = 1; index < account.size(); index++) {
                union(account.get(index), id);
            }
            id++;
        }
        for (List<String> account : accounts) {
            result.put(counter, new HashSet<>());

            // result.get(counter).add(account.get(0));
            for (index = 1; index < account.size(); index++) {
                email = account.get(index);
                tempCount = findv2(email);
                System.out.println("EWmail " + email + "   counter " + counter);
                result.get(tempCount).add(email);
            }

            if (result.get(counter).size() == 0)
                result.remove(counter);

            counter++;
        }

        return new ArrayList<>();
    }

    public static void main(String[] args) {
        MergeEmail accounteMerge = new MergeEmail();
        List<List<String>> accounts = List.of(
                List.of("John", "a@mail.com", "b@mail.com"),
                List.of("John", "c@mail.com", "d@mail.com"),
                List.of("John", "b@mail.com", "c@mail.com"),
                List.of("John", "e@mail.com"),
                List.of("Mary", "f@mail.com"));
        List<List<String>> accounts2 = List.of(
                List.of("John", "a@mail.com", "b@mail.com"),
                List.of("John", "a@mail.com", "b@mail.com"));
        List<List<String>> accounts3 = List.of(
                List.of("John", "a@mail.com"),
                List.of("John", "b@mail.com"),
                List.of("John", "b@mail.com", "a@mail.com"));

        List<List<String>> accounts4 = List.of(
                List.of("John", "a@mail.com"),
                List.of("John", "b@mail.com"),
                List.of("John", "c@mail.com"),
                List.of("John", "a@mail.com", "c@mail.com"),
                // 4-> 1, 2
                List.of("John", "b@mail.com", "c@mail.com"));

        System.out.println(accounteMerge.accountsMerge(accounts4));
    }
}
