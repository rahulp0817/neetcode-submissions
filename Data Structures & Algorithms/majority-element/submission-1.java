class Solution {
    public int majorityElement(int[] nums) {
        HashMap<Integer, Integer> map = new HashMap<>();
        int maxCount = 0;
        int mostFrequent = nums[0];

        for(int num: nums) {
            int currentCount = map.getOrDefault(num, 0) + 1;
            map.put(num, currentCount);

            if(currentCount > maxCount) {
                maxCount = currentCount;
                mostFrequent = num;
            }
        }

        return mostFrequent;

    }
}