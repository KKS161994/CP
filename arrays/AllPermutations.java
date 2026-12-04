
import java.util.HashSet;
import java.util.List;
import java.util.Scanner;

class AllPermutations {

    private static void permute(String inputString) {

        final HashSet<String> permutations = new HashSet<>();
        boolean[] used = new boolean[inputString.length()];
        listPermutations(inputString, new StringBuilder(), used, permutations);
        for (String item : permutations) {
            System.out.println(item);
        }
    }

    private static void listPermutations(String inputString,
            StringBuilder outputString, boolean[] used, HashSet<String> permutations) {

        if (outputString.length() == inputString.length()) {
            permutations.add(outputString.toString());
            return;
        }
        for (int i = 0; i < inputString.length(); i++) {
            if (used[i] == false) {
                used[i] = true;
                outputString.append(inputString.charAt(i));
                listPermutations(inputString, outputString, used, permutations);
                outputString.deleteCharAt(outputString.length() - 1);
                used[i] = false;
            }
        }
    }

private static void permutev1(String inputString) {

        char[] chars = inputString.toCharArray();
        Arrays.sort(chars);

        List<String> result = new ArrayList<>();

        listPermutations(
                chars,
                new StringBuilder(),
                new boolean[chars.length],
                result);
                
}

    private static void listPermutations(
            char[] input,
            StringBuilder output,
            boolean[] used,
            List<String> permutations) {

        if (output.length() == input.length) {
            permutations.add(output.toString());
            return;
        }

        for (int i = 0; i < input.length; i++) {

            if (used[i]) {
                continue;
            }

            if (i > 0 &&
                    input[i] == input[i - 1] &&
                    !used[i - 1]) {
                continue;
            }

            used[i] = true;
            output.append(input[i]);

            listPermutations(input, output, used, permutations);

            output.deleteCharAt(output.length() - 1);
            used[i] = false;
        }
    }

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            String inputString = scanner.nextLine();

            permute(inputString);

        }
    }
}