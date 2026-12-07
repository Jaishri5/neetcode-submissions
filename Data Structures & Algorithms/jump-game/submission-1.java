class Solution {
    public boolean canJump(int[] nums) {
       
        int farthestJump=0;//3
      
        for(int i=0;i<nums.length;i++){
            if(i>farthestJump){
                return false;
            }
            
            
            farthestJump=Math.max(i+nums[i],farthestJump);
            if(farthestJump>=nums.length-1){
                return true;
            }

        }
        return false;
    }
}
