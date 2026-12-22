class Solution {
    public String defangIPaddr(String address) {
        String res = "";
        char[] chars = address.toCharArray();
        for(int i = 0;i<address.length();i++){
            if(chars[i]=='.'){
                res = res+"[.]";
            }
            else{
                res = res+chars[i];
            }
        }
        return res;
    }
}