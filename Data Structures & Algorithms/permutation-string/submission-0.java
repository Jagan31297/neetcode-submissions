class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int[] s1Arr = new int[26];
        int[] s2Arr = new int[26];
        for(int i=0; i<s1.length(); i++){
            s1Arr[s1.charAt(i) - 'a'] += 1;
        }
        int l=0;
        String arr1 = Arrays.toString(s1Arr);
        for(int r=0;r<s2.length();r++){
            s2Arr[s2.charAt(r) - 'a'] += 1;
            if(r-l+1 == s1.length()){
                if(arr1.equals(Arrays.toString(s2Arr))){
                    return true;
                }
                s2Arr[s2.charAt(l) - 'a'] -= 1;
                l++;
            }
        }
        return false;
     }
}
