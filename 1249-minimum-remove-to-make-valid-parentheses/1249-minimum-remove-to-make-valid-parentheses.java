class Solution {
    public String minRemoveToMakeValid(String s) {

        Stack<Integer> stk = new Stack<>();
        boolean[] mark = new boolean[s.length()];

        for(int i = 0; i < s.length(); i++){
            char ch = s.charAt(i);

            if(ch == '('){
                stk.push(i);
            } else if(ch == ')'){
                if(!stk.isEmpty()){
                    stk.pop();
                } else{
                    mark[i] = true;
                }
            }
        }

        while(!stk.isEmpty()){
            mark[stk.pop()] = true;
        }

        StringBuilder result = new StringBuilder();

        for(int i = 0; i < s.length(); i++){
            if(!mark[i]){
                result.append(s.charAt(i));
            }
        }

        return result.toString();
    }
}