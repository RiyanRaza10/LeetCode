class Pair{
    String word;
    int steps;
    Pair(String s , int st){
        this.word = s;
        this.steps = st;
    }
}

class Solution {
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        HashMap<String , Integer> map = new HashMap<>();
        for(int i=0 ; i<wordList.size() ; i++) map.put(wordList.get(i) , i);

        Queue<Pair> q = new ArrayDeque<>();
        q.offer(new Pair(beginWord, 1));

        while(!q.isEmpty()){
            Pair currPair = q.poll();
            if(currPair.word.equals(endWord)) return currPair.steps; // Found

            char[] s = currPair.word.toCharArray();
            int currSteps = currPair.steps;

            // For each letter in s , try to change it
            for(int i=0 ; i<s.length ; i++){

                for(char ch = 'a' ; ch <= 'z' ; ch++){
                    if(ch != s[i]){
                        // Change current letter
                        char temp = s[i];
                        s[i] = ch;

                        String newWord = new String(s);

                        if(map.containsKey(newWord)) {
                            q.offer((new Pair(newWord , currSteps+1)));
                            map.remove(newWord); // Remove coz its used
                        }

                        // Place back used letter
                        s[i] = temp;
                    }
                }
            }
        }

        return 0; 
    }
}