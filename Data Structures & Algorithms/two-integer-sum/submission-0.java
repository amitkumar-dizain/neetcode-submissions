class Solution {
    public int[] twoSum(int[] nums, int target) {
    Map<Integer,Integer> map = new HashMap<>();
    int[] res = new int[2];
       for(int num = 0; num < nums.length; num++) {
        int diff = target - nums[num];
        
        System.out.println(map);
        if(map.containsKey(diff)){
            res[0] = map.get(diff);
            res[1] = num;
            return res;
        }
        map.put(nums[num],num);
       }
       return res;
    }
   
}
