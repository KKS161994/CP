// You're working on a system made up of many components, 
// where some components depend on others. If a vulnerability (vuln_id) 
// is discovered in a component, it may also impact other components that depend on it, 
// directly or through a chain of dependencies.

// New requirements will be raised by your security and audit team, 
// and you'll implement solutions iteratively to address those needs.

// Problem: You are given:

// The list of components and their dependencies.
// A list of open vulnerabilities, and the components they're directly in.
// Implement a method to list all components directly or transitively impacted
//  by a given vuln_id.

/**
 * 
 * Componentn would have dependency a-> (b,c,d )
 * 
 * vulnerbailit - (123, b)
 * 
 * Clarifyingsome thing 
 * is there component posibility with 0 dependency - 
 * a -b
 * b-a  SKip cycle 
 * 
 * initialise([a,b],[b,c], [vul{1,a},])
 * 
 * which which compoent are affect that these vul 
 * 
 * vulnerability {5,e} -> e
 * a should be 
 * 
 * {compoent which will }
 * 
 * 
 * TestFile
 * 
 * 
 * time complexity number of syste
 * 
 * 10
 * 
 * max(numer of vulnerability, number of component)
 * 
 * traverse through vulnerabilut componet exi
 * 
 * O(input size( n unpits) , number of vulnerabilit(m)) 
 * 
 *  
 * 
 */

//    ("A", "B"),

//     ("B", "C"),

//     ("C", "D"),

//     ("E", "C"),

//     ("F", "G")

// ]

// vuln_components = [

//     ("VULN-1234", "D"),

//     ("VULN-5678", "G")

// ]

// vuln_id_to_check = "VULN-1234"

// Expected output: ["D", "C", "B", "A", "E"]

// # Dependency visualisation:

// # A → B → C → D

// # E → C

// # F → G

// # Explanation: VULN-1234 directly affects D.

// # Traversing upstream: D impacts C, C impacts B and E, B impacts A.

import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

class TestFile {

    static class Node {
        String vulId;
        String dependency;

        Node(String vulId, String dependency) {
            this.vulId = vulId;
            this.dependency = dependency;
        }
    }

    public static HashMap<String, Set<String>> findVulnerabilitySet(String[][] dependendecies,
            String[][] vulnerabilties) {
        Map<String, Set<String>> graph = new HashMap<>();

        Set<String> component = new HashSet<>();
        for (String[] dep : dependendecies) {
            String destination = dep[0];
            String source = dep[1];
            graph.putIfAbsent(source, new HashSet<>());
            graph.get(source).add(destination);
            component.add(source);
            component.add(destination);
        }

        // num of depenceis

        ArrayDeque<Node> queue = new ArrayDeque<>();
        HashMap<String, Set<String>> result = new HashMap<>();
        HashSet<String> visited = new HashSet<>();
        for (String[] vulnerabilty : vulnerabilties) {
            String id = vulnerabilty[0];
            String comp = vulnerabilty[1];
            queue.addLast(new Node(id, comp));
            result.putIfAbsent(id, new HashSet<>());
            result.get(id).add(comp);
        }

        // N -> number of compoent
        // O(Max(N, D)) -> O(number of dependecy) will be answer 
        // number of component
        // component 
        // 
        while (!queue.isEmpty()) {

            Node node = queue.pollFirst();
            String vulId = node.vulId;
            String dep = node.dependency;

            if (!component.contains(dep))
                continue;
            if (!graph.containsKey(dep)) {
                visited.add(dep);
                result.get(vulId).add(dep);
                continue;
            }

            for (String edge : graph.get(dep)) {
                if (!visited.contains(edge)) {
                    result.get(vulId).add(edge);
                    queue.addLast(new Node(vulId, edge));
                    visited.add(edge);
                }
            }
        }

        return result;
    }

    public static void main(String[] args) {
        String[][] dependencies = { { "A", "B" },

                { "B", "C" },

                { "C", "D" },

                { "E", "C" },

                { "F", "G" } };
        String[][] vuln_components = {
                { "VULN-1234", "D" }
                // ("VULN-5678", "G")
        };
        HashMap<String, Set<String>> result = findVulnerabilitySet(dependencies, vuln_components);
        for (Map.Entry<String, Set<String>> entry : result.entrySet()) {
            String key = entry.getKey();
            System.out.print("Vul " + key + "   ->   ");
            for (String item : entry.getValue()) {
                System.out.print(item + "   ");
            }
            System.out.println();
        }

        // for (String item : result.get("VULN-1234")) {
        //         System.out.print(item + "   ");
        //     }
    }

}
