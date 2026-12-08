//  Can we trust the stroing is valid 
// will caharceter be always small
// i am having case sensitive output

import java.util.Stack;

/**
 * Input: "3[a]2[bc]"
 * Output: "aaabcbc"
 * 
 * Input: "3[a2[c]]"
 * Output: "accaccacc"
 * 
 * Input: "2[abc]3[cd]ef"
 * Output: "abcabccdcdcdef"
 * DecodeString
 */

public class DecodeString {

    static enum Type {
        OPEN,
        CLOSED,
    }

    static enum StrType {
        Digit,
        Bracket,
        Str,
    }

    public String decodeString(String s) {
        Stack<String> stack = new Stack<>();
        StringBuilder sb = new StringBuilder();

        for (char ch : s.toCharArray()) {

            String chStr = formString(ch);
            if (stack.isEmpty()) {
                stack.push(chStr);
                continue;
            }
            sb.setLength(0);
            switch (getType(chStr)) {
                case StrType.Bracket:
                    // Open bracket
                    if (get(chStr) == Type.OPEN) {
                        sb.append(chStr);
                        break;
                    }
                    // close bracket
                    while (!stack.peek().equals("[")) {
                        sb.append(stack.pop());
                    }
                    stack.pop();
                    int digit = Integer.parseInt(stack.pop());
                    getString(sb, digit);

                    if (!stack.isEmpty() && getType(stack.peek()) == StrType.Str) {
                        sb.insert(0, stack.pop());
                    }
                    break;

                case StrType.Digit:
                    if (isDigit(stack.peek())) {
                        sb.append(stack.pop());
                    }
                    sb.append(chStr);
                    break;

                default:

                    if (getType(stack.peek()) == StrType.Str)
                        sb.append(stack.pop());
                    sb.append(chStr.toString());
                    break;
            }
            stack.push(new String(sb.toString()));
        }
        return stack.peek();
    }

    private void getString(StringBuilder sb, int count) {
        String temp = sb.toString();
        while (count > 1) {
            sb.append(temp);
            count--;
        }
    }

    private StrType getType(String s) {
        if (isDigit(s))
            return StrType.Digit;
        if (isBracket(s))
            return StrType.Bracket;

        return StrType.Str;
    }

    private String formString(char c) {
        return c + "";
    }

    private boolean isDigit(String str) {
        return str.charAt(0) >= '0' && str.charAt(0) <= '9';
    }

    private boolean isBracket(String str) {
        return str.charAt(0) == '[' || str.charAt(0) == ']';
    }

    private Type get(String str) {
        return str.charAt(0) == '[' ? Type.OPEN : Type.CLOSED;
    }



    public static void main(String[] args) {
        DecodeString sol = new DecodeString();
        System.out.println(sol.decodeString(
                "1[b]")); // aaabcbc
        System.out.println(sol.decodeString(
                "3[a]2[bc]")); // aaabcbc

        System.out.println(sol.decodeString(
                "3[a2[c]]")); // accaccacc

        System.out.println(sol.decodeString(
                "2[abc]3[cd]ef")); // abcabccdcdcdef

        System.out.println(sol.decodeString(
                "10[a]")); // aaaaaaaaaa

        System.out.println(sol.decodeString(
                "abc")); // abc

        System.out.println(sol.decodeString(
                "2[a3[b2[c]]]")); // abccbccbccabccbccbcc

        System.out.println(sol.decodeString(
                "abc3[cd]xyz")); // abccdcdcdxyz

        System.out.println(sol.decodeString(
                "1[a]")); // a
    }
}