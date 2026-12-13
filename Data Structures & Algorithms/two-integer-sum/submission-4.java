class Solution {
    public int[] twoSum(int[] nums, int target) {
        //using hashmap
        Map<Integer, Integer> idx = new HashMap();
        for(int i = 0;i < nums.length;i++){
            idx.put(nums[i],i);
        }
        for(int i = 0; i < nums.length;i++){
            int diff = (target - nums[i]);
            if(idx.containsKey(diff) && idx.get(diff) != i){
                return new int[] {i,idx.get(diff)};
            }
        }
        return new int[] {-1,-1};

        //Using nested for loop
        // if(nums.length == 2 && nums[0] + nums[1] == target){
        //     return new int[] {0,1};
        // }
        // for(int i = 0;i < nums.length;i++){
        //     for(int j = i+1;j < nums.length; j++){
        //         if(nums[i] + nums[j] == target){
        //             if(i < j) return new int[] {i,j};
        //             else return new int[] {j,i};
        //         }
        //     }
        // }
        // return new int[] {-1,-1};
    }
}
