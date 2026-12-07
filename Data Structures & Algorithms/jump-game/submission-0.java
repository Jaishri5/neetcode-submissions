class Solution {
    public boolean canJump(int[] nums) {
       
        int farthestJump=0;//3
        int currentFarthest=0;//2
        for(int i=0;i<nums.length;i++){
            if(i>farthestJump){
                return false;
            }
            currentFarthest=i+nums[i];//2
            
            farthestJump=Math.max(currentFarthest,farthestJump);
            if(farthestJump>=nums.length-1){
                return true;
            }

        }
        return false;
    }
}
