class Solution {
    public int lengthOfLongestSubstring(String s) {
        char[] string = s.toCharArray();
        if(string.length == 0){
            return 0;
        }
        int i = 0;
        int j = 1;
        int max = 0;
        Set<Character> set = new HashSet<>();
        set.add(string[i]);
        while(j < string.length && i < string.length){
            if(set.contains(string[j])){
                max = Math.max(max, (j-i));
                set.remove(string[i]);
                i++;
            }
            else{
                set.add(string[j]);
                j++;
            }
        }
        return Math.max(max, (j-i));
    }
}
