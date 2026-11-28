class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        int len = 0;
        int maxLen = 0;
        int n = nums.length;
        for(int num:nums){
            set.add(num);
        }

        for(int i = 0; i < n; i++){
            if(!set.contains(nums[i] - 1)){
                int st = nums[i];
                while(set.contains(st)){
                    len++;
                    st++;
                }
                maxLen = Math.max(maxLen,len);
                len = 0;
            }
        }

        return maxLen;
    }
}
