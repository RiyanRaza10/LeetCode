class Solution {
    public String decryptMessage(String s) {
        int num = 0;
        StringBuilder res = new StringBuilder();
        StringBuilder curr = new StringBuilder();

        for(char ch : s.toCharArray()){
            if(ch == ' '){

                res.append(solve(curr.toString() , num));
                
                if(res.length() != 0) res.append(" ");
                curr = new StringBuilder();
                num = 0;
            }
            else if(ch == '#') num = 0;
            else if(Character.isDigit(ch)) num = num*10 + (ch-'0');
            else curr.append(ch);

        }

        // if s doesn;t end with a space
        if(num != 0) res.append(solve(curr.toString() , num));

        return res.toString();
    }

    String solve(String s , int num){
        num %= 26;
        StringBuilder res = new StringBuilder();

        for(char ch : s.toCharArray()){
            if((int)(ch - num) < 97){   
                // 123 - 5 - 
                res.append((char)(123 - (num - (ch - 'a'))));
            }
            else res.append((char)(ch - num));
        }

        return res.toString();
    }
}