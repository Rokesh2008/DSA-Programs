class Solution {
    public String replaceDigits(String s) {
        StringBuilder r = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (Character.isDigit(ch)) {
                char prev = s.charAt(i - 1);
                char shifted = (char)(prev + (ch - '0'));
                r.append(shifted);
            } else {
                r.append(ch);
            }
        }
        
        return r.toString();
    }
}