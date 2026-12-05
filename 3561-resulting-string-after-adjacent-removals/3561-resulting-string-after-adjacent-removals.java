class Solution {
    public String resultingString(String s) {

        Stack<Character> stack = new Stack<>();

        for(int i = 0; i<s.length(); i++){

            char ch = s.charAt(i);

            if(stack.empty()) {
                stack.push(ch);
                continue;
            }

            int value = (ch - '0') - (stack.peek() - '0');
            if(value == 1 || value == -1 || Math.abs(value) == 25) stack.pop();

            else stack.push(ch);
        }

        StringBuilder sb = new StringBuilder();

        for (char ch : stack) sb.append(ch);

        return sb.toString();
    }
}