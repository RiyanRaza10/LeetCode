class Solution {
    public int secondHighest(String s) {
    int largest = -1 , sec_largest = -1 , digit_cnt = 0 ;

    for(int i=0 ; i<s.length() ; i++){
        if(s.charAt(i) >= 48 && s.charAt(i) <= 57){
            int num = (s.charAt(i) - 48);
            if(num > largest){
                sec_largest = largest;
                largest = num;
            }
            if(largest > num && sec_largest < num){
                sec_largest = num;
            }
        }
    }

    return sec_largest;  
    }
}