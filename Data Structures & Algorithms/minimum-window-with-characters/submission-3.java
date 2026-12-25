class Solution {
    public String minWindow(String s, String t) {
        if(s.length() < t.length()){
            return "";
        }
        int[] tCountArray = new int[26];
        int[] sCountArray = new int[26];
        Map<Character, Integer> tCountMap = new HashMap<>();
        Map<Character, Integer> sCountMap = new HashMap<>();
        for(int i=0; i<t.length();i++){
            tCountMap.put(t.charAt(i), tCountMap.getOrDefault(t.charAt(i), 0) + 1);
        }
        int startIndex = 0;
        for(int i=0;i<s.length();i++){
            if(tCountMap.containsKey(s.charAt(i))){
                startIndex = i;
                break;
            }
        }
        int endIndex = startIndex;
        int finalStartIndex = 0;
        int finalEndIndex = Integer.MAX_VALUE - 1;
        while(endIndex < s.length()){
            sCountMap.put(s.charAt(endIndex), sCountMap.getOrDefault(s.charAt(endIndex), 0) + 1);
            if((endIndex - startIndex)+1 >= t.length()){
                if(checkForValidSubString(sCountMap, tCountMap)){
                    if((endIndex - startIndex)+1 < (finalEndIndex - finalStartIndex)+1){
                        finalStartIndex = startIndex;
                        finalEndIndex = endIndex;
                    }
                    while(startIndex < endIndex){
                        sCountMap.put(s.charAt(startIndex), sCountMap.getOrDefault(s.charAt(startIndex), 0) - 1);
                        startIndex++;
                        if(checkForValidSubString(sCountMap, tCountMap) && (endIndex - startIndex)+1 < (finalEndIndex - finalStartIndex)+1){
                            finalStartIndex = startIndex;
                            finalEndIndex = endIndex;
                        }
                        else{
                            if(tCountMap.containsKey(s.charAt(startIndex))){
                                break;
                            }
                        }
                    }
                }
                
            }
            endIndex++;
        }
        if(finalEndIndex == Integer.MAX_VALUE-1){
            return "";
        }
        else{
            return s.substring(finalStartIndex, finalEndIndex+1);
        }
    }

    public boolean checkForValidSubString(Map<Character, Integer> s, Map<Character, Integer> t){
        boolean valid = true;
        for(Map.Entry<Character, Integer> entry : t.entrySet()){
            Character key = entry.getKey();
            Integer value = entry.getValue();
            if(s.getOrDefault(key, 0) < value){
                valid = false;
                break;
            }
        }
        return valid;
    }
}
