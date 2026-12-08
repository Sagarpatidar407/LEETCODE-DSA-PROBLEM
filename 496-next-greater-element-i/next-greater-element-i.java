class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {

        Stack<Integer> stack = new Stack<>();
        HashMap<Integer, Integer> map = new HashMap<>();

        for(int i=0;i<nums2.length;i++){

            int curr = nums2[i];

            while(!stack.isEmpty() && curr>stack.peek()){
                int smaller = stack.pop();
                map.put(smaller, curr);
            }

            stack.push(curr);

        }

        int[] arr = new int[nums1.length];

        for(int j=0;j<nums1.length;j++){
            arr[j] = map.getOrDefault(nums1[j], -1);
        }

        return arr;

        
    }
}