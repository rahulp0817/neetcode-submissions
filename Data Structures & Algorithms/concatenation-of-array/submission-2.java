class Solution {
    public int[] getConcatenation(int[] nums) {
        ArrayList<Integer> result = new ArrayList<>();
        
        for(int num: nums) {
            result.add(num);
        }

        for(int num: nums) {
            result.add(num);
        }

        int[] ans = new int[result.size()];
        for(int i = 0; i < result.size(); i++) {
            ans[i] = result.get(i);
        }

        return ans;
    }
}