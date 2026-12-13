class Solution {
    public int[] twoSum(int[] nums, int target) {
        if(nums.length == 2 && nums[0] + nums[1] == target){
            return new int[] {0,1};
        }
        for(int i = 0;i < nums.length;i++){
            for(int j = i+1;j < nums.length; j++){
                if(nums[i] + nums[j] == target){
                    if(i < j) return new int[] {i,j};
                    else return new int[] {j,i};
                }
            }
        }
        return new int[] {-1,-1};
    }
}
