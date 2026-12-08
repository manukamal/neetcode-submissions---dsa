class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer,Integer> count_map = new HashMap<>();
        for(int num:nums){
            count_map.put(num,count_map.getOrDefault(num,0)+1);
        }
        List<Integer>[] bucket = new List[nums.length+1];
        for(int i=0;i<bucket.length;i++){
            bucket[i] = new ArrayList<>();
        } 
        for(int key:count_map.keySet()){
            int freq = count_map.get(key);
            bucket[freq].add(key);
        }
        int[] res = new int[k];
        int index = 0;
        for(int freq = bucket.length-1;freq>=0 && index<k;freq--){
            for(int num:bucket[freq]){
                res[index++] = num;
                if(index==k){
                    return res;
                }
            }
        }
        return res;
    }
}
