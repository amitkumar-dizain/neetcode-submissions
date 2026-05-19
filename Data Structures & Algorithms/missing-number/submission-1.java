class Solution {
    public int missingNumber(int[] nums) {
        int xorsum = 0;
        int length = nums.length;
        for(int num:nums){
            xorsum = xorsum ^ num;
        }
        
        while(length != 0){
            xorsum = xorsum ^ length;
            length--;
        }
        return xorsum;
    }
}
