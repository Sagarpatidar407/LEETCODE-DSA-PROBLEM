class Solution {
    public int[] dailyTemperatures(int[] temp) {

        Stack<Integer> stack = new Stack<>();
        int[] arr = new int[temp.length];

        for(int i=0;i<temp.length;i++){

            int curr = temp[i];

            while(!stack.isEmpty() && curr>temp[stack.peek()]){
                int prev_in = stack.pop();
                arr[prev_in] = i - prev_in;
            }

            stack.push(i);
        }

        return arr;
        
    }
}