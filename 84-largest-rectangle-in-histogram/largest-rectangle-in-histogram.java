class Solution {
    public int largestRectangleArea(int[] heights) {
        
        Stack<Integer> stack = new Stack<>();
        int n = heights.length;
        int maxHeigth = 0;

        for(int i=0;i<=n;i++){

            int curr = i == n ? 0 : heights[i];

            while(!stack.isEmpty() && heights[stack.peek()] > curr){

                int height = heights[stack.pop()];

                int right_b = i;
                int left_b = stack.isEmpty() ? -1 : stack.peek();

                int width = right_b - left_b - 1;

                maxHeigth = Math.max(maxHeigth, (height * width));

            }

            stack.push(i);

        }

        return maxHeigth;


    }
}