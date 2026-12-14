class Solution {
    public String makeGood(String s) {
        Stack<Character> stk = new Stack<>();

        for(char ch : s.toCharArray()){
            if(!stk.isEmpty() && 
            Character.toLowerCase(ch) == Character.toLowerCase(stk.peek()) 
            && ch != stk.peek()){
                stk.pop();
            } else{
                stk.push(ch);
            }
        }

        StringBuilder sb = new StringBuilder();

        for(char ch : stk){
            sb.append(ch);
        }

        return sb.toString();
    }
}