class Solution {
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()){
            return false;
        }
        Map<Character,Integer> strMapA = new HashMap<>();
        Map<Character,Integer> strMapB = new HashMap<>();
        for(int i = 0 ; i < s.length() ; i++ ){
            strMapA.put(s.charAt(i),strMapA.get(s.charAt(i)) == null ? 1 : strMapA.get(s.charAt(i))+1);
            strMapB.put(t.charAt(i),strMapB.get(t.charAt(i)) == null ? 1 : strMapB.get(t.charAt(i))+1);
        }
        return strMapA.equals(strMapB);
    }
    
}
