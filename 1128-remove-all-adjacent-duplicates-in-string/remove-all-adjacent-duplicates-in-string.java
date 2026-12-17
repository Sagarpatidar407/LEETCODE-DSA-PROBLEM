class Solution {
    public String removeDuplicates(String s) {

        Stack<Character> stack = new Stack<>();

        for(char ch : s.toCharArray()){

            if(stack.isEmpty()){
                stack.push(ch);
            }else if(stack.peek().equals(ch)){
                stack.pop();
            }else{
                stack.push(ch);
            }
        }

        StringBuilder str = new StringBuilder();

        for(char dir: stack){
            str.append(dir);
        }

        return str.toString();

        
    }
}