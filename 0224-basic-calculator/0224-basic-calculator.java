class Solution {
    public int calculate(String s) {
        Deque<Integer> stack = new ArrayDeque<>();
        int ans = 0;
        int number = 0;
        int sign = 1;
        for(char ch:s.toCharArray()){
            if(Character.isDigit(ch)){
                number = number * 10 + (ch-'0');
            }else if(ch == '+' || ch == '-'){
                ans += sign * number;
                number = 0;
                sign = (ch == '+')?1:-1;
            }else if(ch == '('){
                stack.push(ans);
                stack.push(sign);
                ans = 0;
                sign = 1;
            }else if(ch == ')'){
                ans += sign * number;
                number = 0;
                ans *= stack.pop();
                ans += stack.pop();
            }
        }
        return ans+sign*number;
    }
}