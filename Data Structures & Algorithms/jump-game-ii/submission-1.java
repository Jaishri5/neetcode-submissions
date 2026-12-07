class Solution {
    public int jump(int[] nums) {
        if(nums.length<=1){
            return 0;
        }
        int currentEnd=0;//2
        int jump=0;
        int farthestJump=0;//5
        for(int i=0;i<nums.length;i++){
          
            farthestJump=Math.max(i+nums[i],farthestJump);
            
            if(i==currentEnd){
                jump++;
                currentEnd=farthestJump;
            }
            if(currentEnd>=nums.length-1){
                return jump;
            }

           

        }
        return jump;
    }
}
