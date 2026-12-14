class Solution {
    public String decodeString(String s) {

        Stack<Integer> countStack = new Stack<>();
        Stack<String> stringStack = new Stack<>();

        StringBuilder current = new StringBuilder();
        int count = 0;

        for (char ch : s.toCharArray()) {

            if (Character.isDigit(ch)) {
                count = count * 10 + (ch - '0');
            }

            else if (ch == '[') {
                countStack.push(count);
                stringStack.push(current.toString());

                count = 0;
                current.setLength(0);
            }

            else if (ch != ']') {
                current.append(ch);
            }

            else {
                int k = countStack.pop();
                String prev = stringStack.pop();

                StringBuilder repeated = new StringBuilder();

                while (k > 0) {
                    repeated.append(current);
                    k--;
                }

                current = new StringBuilder(prev + repeated);
            }
        }
        return current.toString();
    }
}