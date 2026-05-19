class Solution {
    public int pivotIndex(int[] nums) {
        int leftSum = 0;
        int rightSum = 0;
        int res = -1;
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            leftSum += nums[i];
            map.put(i,leftSum);
        }
        for (int j = nums.length-1; j >= 0; j--) {
            rightSum += nums[j];
            if(map.containsValue(rightSum) && map.get(j)==rightSum){
                res = j;
            }
            map.put(j,rightSum);
        }
        return res;
    }
}