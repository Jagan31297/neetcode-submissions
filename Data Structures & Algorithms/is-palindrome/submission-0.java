class Solution {
    public boolean isPalindrome(String s) {
        int i = 0;
        int j = s.length()-1;
        while(i<j){
            int leftChar = Character.toLowerCase(s.charAt(i));
            int rightChar = Character.toLowerCase(s.charAt(j));
            if(!((leftChar >= 48 && leftChar <= 57) || 
                (leftChar >= 65 && leftChar <= 90) ||
                (leftChar >= 97 && leftChar <= 122))){
                    i++;
                }
            else if(!((rightChar >= 48 && rightChar <= 57) || 
                (rightChar >= 65 && rightChar <= 90) ||
                (rightChar >= 97 && rightChar <= 122))){
                    j--;
                }
            else if(leftChar == rightChar){
                    i++;
                    j--;
                }
            else{
                    return false;
                }
        }
        return true;
    }
}
