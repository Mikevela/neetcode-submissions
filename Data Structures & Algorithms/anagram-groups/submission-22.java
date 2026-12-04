class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String, List<String>> newString = new HashMap<>();
        for (String s : strs){
            int[] count = new int[26];
            for (char c : s.toCharArray()){
                count[c - 'a']++;
            }
            String key = Arrays.toString(count);
            newString.putIfAbsent(key, new ArrayList<>());
            newString.get(key).add(s);
        }
        return new ArrayList<>(newString.values());
    }
}
