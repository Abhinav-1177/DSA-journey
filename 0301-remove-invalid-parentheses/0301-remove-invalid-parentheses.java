class Solution {
    Set<String> set = new HashSet<>();
    void helper(int i, String s, String op, int left, int right, int count) {
        if (i == s.length()) {
            if (left == 0 && right == 0 && count == 0) {
                set.add(op);
            }
            return;
        }
        char ch = s.charAt(i);
        if (ch == '(' && left > 0) {
            helper(i + 1, s, op, left - 1, right, count);
        }
        if (ch == ')' && right > 0) {
            helper(i + 1, s, op, left, right - 1, count);
        }
        if (ch == '(') {
            helper(i + 1, s, op + ch, left, right, count + 1);
        }
        else if (ch == ')') {
            if (count > 0) {
                helper(i + 1, s, op + ch, left, right, count - 1);
            }
        }
        else {
            helper(i + 1, s, op + ch, left, right, count);
        }
    }

    public List<String> removeInvalidParentheses(String s) {

        int left = 0;
        int right = 0;

        // Find minimum number of '(' and ')' to remove
        for (char ch : s.toCharArray()) {

            if (ch == '(') {
                left++;
            }
            else if (ch == ')') {

                if (left > 0) {
                    left--;
                }
                else {
                    right++;
                }
            }
        }

        helper(0, s, "", left, right, 0);

        return new ArrayList<>(set);
    }
}