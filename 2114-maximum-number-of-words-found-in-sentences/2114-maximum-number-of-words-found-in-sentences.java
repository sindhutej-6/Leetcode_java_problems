class Solution {
    public int mostWordsFound(String[] sentences) {
        int maxi=0;
        for(String s:sentences){
            int temp=0;
            for(int i=0;i<s.length();i++){
                if(s.charAt(i)==' '){
                    temp++;
                }
            }
            maxi = Math.max(maxi,temp+1);
            
        }
        return maxi;
    }
}