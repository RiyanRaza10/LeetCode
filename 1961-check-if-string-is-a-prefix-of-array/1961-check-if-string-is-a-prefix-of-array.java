class Solution {
    public boolean isPrefixString(String s, String[] words) {
    StringBuilder res = new StringBuilder();

    for(int i=0 ; i<words.length ; i++){
        res.append(words[i]);
        if(res.length() == s.length()){
            return res.toString().equals(s) ? true : false;
        }
    }
    return false;
    }
}