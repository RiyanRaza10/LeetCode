class Solution {

    public String replaceDigits(String s) {

        StringBuilder res = new StringBuilder();
    
        for(int i=0 ; i<s.length() ; i++){
            char ch = s.charAt(i);

            if( ch >= 97 && ch <= 122 ) res.append(ch);

            else{
                res.append((char)(s.charAt(i-1) + (ch - '0')));
            } 

        }
        
        return res.toString();
    }
}