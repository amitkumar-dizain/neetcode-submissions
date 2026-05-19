class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
       List<List<Integer>> res = new ArrayList<>();

    Set<List<Integer>> set = new HashSet<>();

    for (int i = 0; i < nums.length - 2; i++) {

        Map<Integer, Integer> map = new HashMap<>();

        for (int j = i + 1; j < nums.length; j++) {

            int comp = 0 - nums[i] - nums[j];

            // check if needed number already appeared
            if (map.containsKey(comp)) {

                List<Integer> temp = Arrays.asList(
                        nums[i],
                        comp,
                        nums[j]
                );

                Collections.sort(temp);

                set.add(temp);
            }

            // store current number
            map.put(nums[j], j);
        }
    }

    res.addAll(set);

    return res;
    }
}
