class Solution {
    public String reorganizeString(String s) {
        int[] freq = new int[26];
        for(char ch : s.toCharArray()) freq[ch - 'a']++;

        int totalChars = s.length();
        StringBuilder res = new StringBuilder();

        while(totalChars > 0){
            // Choose char with max. freq
            int maxFreq = -1;
            int firstChar = -1;

            for(int i=0 ; i<26 ; i++){
                if(freq[i] > maxFreq && freq[i] > 0){
                    maxFreq = freq[i];
                    firstChar = i;
                }
            }

            res.append((char)(firstChar + 97));
            totalChars--;  
            freq[firstChar]--;   
            
            // Choose another character with max. freq other than first character
            int secFreq = -1;
            int secChar = -1;

            if(totalChars > 0){
                for(int i=0 ; i<26 ; i++){
                    if(freq[i] > secFreq && freq[i] > 0 && i != firstChar){
                        secFreq = freq[i];
                        secChar = i;
                    }
                }
            }

            // Couln't choose a valid character
            if(secChar == -1 && totalChars > 0) return "";

            else if(secChar != -1){
                res.append((char)(secChar + 97));
                freq[secChar]--;
                totalChars--;
            }

        }

        return res.toString();
    }
}