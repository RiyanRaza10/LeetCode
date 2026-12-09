class Solution {
    public String addBinary(String a, String b) {
        StringBuilder res = new StringBuilder();
        int i = a.length()-1 , j = b.length()-1;
        int carry = 0;

        while(i >= 0 || j >=0 || carry > 0){
            int a1 = i >= 0? a.charAt(i)-'0' : 0;
            int b1 = j >= 0? b.charAt(j)-'0' : 0;
            int currSum = a1 + b1 + carry;
            carry = currSum > 1 ? 1 : 0;

            if(currSum <= 1) res.append(currSum);
            else if(currSum == 2) res.append("0");
            else if(currSum == 3) res.append("1");

            i--;
            j--;
        }

        return res.reverse().toString();
    }
}