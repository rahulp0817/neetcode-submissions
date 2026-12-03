class Solution {
    public int[] getConcatenation(int[] nums) {

        int n = nums.length;

        int[] result = new int[2 * n]; 

        for(int i = 0; i < n; i++) {
            result[i] = result[i + n] = nums[i]; // [1, _, _, _, _, _, _, _]
            // result[i + n] = nums[i]; 
            // 1st iteration: [1, _, _, _, 1, _, _, _]  2nd [1, 2, _, _, 1, 2, _, _] ....
        }
        
        return result;
    }
}