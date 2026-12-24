import java.util.*;
class Solution {
    public int maximumNumberOfStringPairs(String[] words) {
        Map<String,Integer> wordsMap = new HashMap<>();
        int pairs = 0;
        for(String s: words){
            char[] c = s.toCharArray();
            Arrays.sort(c);
            String newString = "";
            for(int i =0;i<s.length();i++){
                newString = newString + c[i];
            }
            if(wordsMap.containsKey(newString)){
                pairs+=wordsMap.get(newString);
                wordsMap.put(newString,wordsMap.get(newString)+1);
            }
            else{
                wordsMap.put(newString,1);
            }
        }
        return pairs;
    }
}