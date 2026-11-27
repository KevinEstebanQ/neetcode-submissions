class Solution {
    public int evalRPN(String[] tokens) {
        Set<String> operators = Set.of("+", "-", "*", "/");
        Deque<Integer> numStack = new ArrayDeque<>();

        for(String token: tokens) {
            if(!operators.contains(token)){
                int numValue = Integer.parseInt(token);
                numStack.push(numValue);
                continue;
            }
            if(token.equals("+")){
                int val1 = numStack.pop();
                int val2 = numStack.pop();
                numStack.push(val1 + val2);
            }
            if(token.equals("-")){
                int val1 = numStack.pop();
                int val2 = numStack.pop();
                numStack.push(val2 - val1);
            }
            if(token.equals("*")){
                int val1 = numStack.pop();
                int val2 = numStack.pop();
                numStack.push(val1 * val2);

            }
            if(token.equals("/")){
                int val1 = numStack.pop();
                int val2 = numStack.pop();
                numStack.push(val2 / val1);

                }
            }
        return numStack.pop();
    }
}
