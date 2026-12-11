class Solution {
    public String decodeString(String s) {

        Stack<Integer> countStack = new Stack<>();
        Stack<String> stringStack = new Stack<>();

        int num = 0;
        StringBuilder curr = new StringBuilder();

        for(char ch : s.toCharArray()){

            if(Character.isDigit(ch)){
                num = num * 10 + (ch - '0');
            }else if(ch == '['){
                countStack.push(num);
                stringStack.push(curr.toString());
                num = 0;
                curr = new StringBuilder();
            }else if(ch == ']'){
                int count = countStack.pop();
                StringBuilder prev = new StringBuilder(stringStack.pop());
                for(int i=0;i<count;i++){
                    prev.append(curr);
                }
                curr = prev;
            }else{
                curr.append(ch);
            }

        }

    return curr.toString();
        
    }
}