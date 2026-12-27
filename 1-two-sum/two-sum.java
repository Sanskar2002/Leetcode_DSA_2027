class Solution {
    public int[] twoSum(int[] nums, int target) {
        int n = nums.length;
        // for(int i=0; i<n; i++){
        //     for(int j=i+1; j<n; j++){
        //         if(nums[i] + nums[j] == target){
        //             return new int[]{i, j};
        //         }
        //     }
        // }
        // return new int[]{};

        Map<Integer, Integer> mp = new HashMap<>();
        // for(int i=0; i<n; i++){
        //     mp.put(nums[i], i);
        // }

        // for(int i=0; i<n; i++){
        //     int complement = target - nums[i];
        //     if(mp.containsKey(complement) && mp.get(complement) != i){
        //         return new int[]{i, mp.get(complement)};
        //     }
        // }

        // return new int[]{};


        for(int i=0; i<n; i++){
            int required = target - nums[i];
            if(mp.containsKey(required)){
                return new int[]{i, mp.get(required)};
            }
            mp.put(nums[i], i);
        }

        return new int[]{};
    }
}