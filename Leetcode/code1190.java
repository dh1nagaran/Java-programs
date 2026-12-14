
class Solution {
    public String reverseParentheses(String s) {
        Stack<Character> k = new Stack<>();
        for (char c : s.toCharArray()) {
            if (c == ')') {
                StringBuilder m = new StringBuilder();
                while (!k.isEmpty() && k.peek() != '(') {
                    m.append(k.pop());
                }
                k.pop(); 
                for (char ch : m.toString().toCharArray()) {
                    k.push(ch);
                }
            } 
            else {
                k.push(c);
            }
        }
        StringBuilder t = new StringBuilder();
        while (!k.isEmpty()) {
            t.append(k.pop());
        }

        return t.reverse().toString();
    }
}
