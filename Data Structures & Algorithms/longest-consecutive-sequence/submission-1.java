class Solution {
    public int longestConsecutive(int[] nums) {
        if(nums==null || nums.length==0){
            return 0;
        }
        Set<Integer> num_set = new HashSet<>();
        for(int num:nums){
            num_set.add(num);
        }

        int longest = 0;
        for(int num:num_set){
            if(!num_set.contains(num-1)){
                int curr_num = num;
                int curr_streak = 1;
                while(num_set.contains(curr_num+1)){
                    curr_num++;
                    curr_streak++;
                }
                longest = Math.max(longest,curr_streak);
            }
        }
        return longest;
    }
}
