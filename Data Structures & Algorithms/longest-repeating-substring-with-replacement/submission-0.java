class Solution {
    public int characterReplacement(String s, int k) {
        Map<Character, Integer> map = new HashMap<>();
        int i = 0;
        int max = 0;
        int res = 0;
        char[] c = s.toCharArray();
        for(int j = 0; j < c.length; j++){
            map.put(c[j], map.getOrDefault(c[j], 0) + 1);
            max = Math.max(max, map.get(c[j]));
            if((j-i+1) - max > k){
                map.put(c[i], map.get(c[i]) - 1);
                i++;
            }
            res = Math.max(res, j-i+1);
        }
        return res;
    }
}
