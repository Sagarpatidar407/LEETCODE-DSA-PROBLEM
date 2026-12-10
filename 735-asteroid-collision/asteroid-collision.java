class Solution {
    public int[] asteroidCollision(int[] ast) {
        
        Stack<Integer> stack = new Stack<>();

        for(int curr : ast){

            boolean alive = true;

            while(alive && !stack.isEmpty() &&  curr<0 && stack.peek()>0){
                int top = stack.peek();

                if(top < -curr){
                    stack.pop(); // collide
                }

                else if(top == -curr){
                    stack.pop();
                    alive = false;
                }else{
                    alive = false;
                }

            }
            if(alive) stack.push(curr);
        }

        int[] arr = new int[stack.size()];
        for(int i=stack.size()-1; i>=0; i--){
            arr[i] = stack.pop();
        }

        return arr;
    }
}