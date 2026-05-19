class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> result = new HashMap<>();
		List<List<String>> op = new ArrayList<>();
		for(String st : strs) {
			String sum = st.chars().sorted().mapToObj(String::valueOf).collect(Collectors.joining());
			List<String> l =  new ArrayList<>(Arrays.asList(st));
			if (result.containsKey(sum)) {
				l.addAll(result.get(sum ));
			}
			result.put(sum , l);
		}
        op.addAll(result.values());
        return op;
    }
}
