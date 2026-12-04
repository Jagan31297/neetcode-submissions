class Solution {
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length())
            return false;
        Map<Character, Integer> sMap = new HashMap<>();
        Map<Character, Integer> tMap = new HashMap<>();
        for(int index = 0; index < s.length(); index++){
            sMap.put(s.charAt(index), sMap.getOrDefault(s.charAt(index), 0) + 1);
        }
        for(int index = 0; index < t.length(); index++){
            tMap.put(t.charAt(index), tMap.getOrDefault(t.charAt(index), 0) + 1);
        }
        for(Map.Entry<Character, Integer> entry : sMap.entrySet()){
            char character = entry.getKey();
            int count = entry.getValue();
            if(tMap.getOrDefault(character, 0) != count)
                return false;
        }
        return true;
    }
}
