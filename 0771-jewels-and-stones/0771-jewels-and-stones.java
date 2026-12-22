class Solution {
    public int numJewelsInStones(String jewels, String stones) {
        char[] chars1 = jewels.toCharArray();
        char[] chars2 = stones.toCharArray();
        int c = 0;
        for(int i = 0;i<jewels.length();i++){
            for(int j = 0;j<stones.length();j++){
                if(chars1[i]==chars2[j]){
                    c++;
                }
            }
        }
        return c;
    }
}