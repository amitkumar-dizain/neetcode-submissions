class Solution {
    public List<List<Integer>> threeSum(int[] nums) {

        Set<List<Integer>> set = new HashSet<>();
        int comp = 0;
        for (int i = 0; i < nums.length; i++) {
            Map<Integer,Integer> map = new HashMap<>();
            for (int j = i + 1; j < nums.length; j++) {
                comp = 0 - nums[i] - nums[j];
                if (map.containsKey(comp)) {
                    List<Integer> threeSum = Arrays.asList(nums[i],nums[j],comp);
                    Collections.sort(threeSum);
                    set.add(threeSum);
                }
                map.put(nums[j], j);
            }
            
        }
        return new ArrayList<>(set);
    }
}
