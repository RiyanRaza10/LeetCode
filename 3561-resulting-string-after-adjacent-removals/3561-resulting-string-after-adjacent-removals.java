class Solution {
    public String resultingString(String s) {
        StringBuilder res = new StringBuilder();

        for(int i=0 ; i<s.length() ; i++){
            char ch = s.charAt(i);

            if(res.length() == 0 || (Math.abs(res.charAt(res.length()-1)-ch) != 1 && Math.abs(res.charAt(res.length()-1)-ch) != 25)) res.append(ch);
            else res.deleteCharAt(res.length()-1);
        }

        return res.toString();
    }
}