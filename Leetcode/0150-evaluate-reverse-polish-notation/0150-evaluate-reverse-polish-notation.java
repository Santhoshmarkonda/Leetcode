class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer> stk = new Stack<>();

        for(String str : tokens){
            if(str.equals("+") || str.equals("-") ||
                str.equals("*") || str.equals("/")){
                int b = stk.pop();
                int a = stk.pop();

                int result = 0;

                if(str.equals("+")){
                    result = a + b;
                } else if(str.equals("-")){
                    result = a - b;
                } else if(str.equals("*")){
                    result = a * b;
                } else{
                    result = a / b;
                }

                stk.push(result);
            } else{
                stk.push(Integer.parseInt(str));
            }
        }
        return stk.peek();
    }
}