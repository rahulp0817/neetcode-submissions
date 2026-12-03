class Solution {
    public int[] getConcatenation(int[] nums) {

        int[] result = new int[2 * nums.length]; 

        for(int i = 0; i < nums.length; i++) {
            result[i] = nums[i]; // [1, _, _, _, _, _, _, _]
            result[i + nums.length] = nums[i]; 
            // 1st iteration: [1, _, _, _, 1, _, _, _]  2nd [1, 2, _, _, 1, 2, _, _] ....
        }
        
        return result;
    }
}