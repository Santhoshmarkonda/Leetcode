class Solution {
    public int calculate(String s) {

        Stack<Integer> stk = new Stack<>();

        int currentNumber = 0;
        char prevOperator = '+';

        for (int i = 0; i <= s.length(); i++) {

            char ch = i < s.length() ? s.charAt(i) : '+';

            if (ch == ' ') {
                continue;
            }

            if (Character.isDigit(ch)) {
                currentNumber = currentNumber * 10 + (ch - '0');
            } else {

                if (prevOperator == '+') {
                    stk.push(currentNumber);
                } else if (prevOperator == '-') {
                    stk.push(-currentNumber);
                } else if (prevOperator == '*') {
                    int top = stk.pop();
                    stk.push(top * currentNumber);
                } else if (prevOperator == '/') {
                    int top = stk.pop();
                    stk.push(top / currentNumber);
                }

                currentNumber = 0;
                prevOperator = ch;
            }
        }

        int sum = 0;

        while (!stk.isEmpty()) {
            sum += stk.pop();
        }

        return sum;
    }
}