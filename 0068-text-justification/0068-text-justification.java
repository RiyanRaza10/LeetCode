class Solution {
    public List<String> fullJustify(String[] words, int maxWidth) {
        List<String> res = new ArrayList<>();

        List<List<String>> list = new ArrayList<>();
        List<String> curr = new ArrayList<>();

        int currRowLen = 0, wordsPicked = 0;

        for (int i = 0; i < words.length; i++) {
            if (currRowLen + words[i].length() + wordsPicked <= maxWidth) {
                curr.add(words[i]);
                currRowLen += words[i].length();
                wordsPicked++;
            } 
            
            else {
                list.add(new ArrayList<>());
                for (int j = 0; j < curr.size(); j++)
                    list.get(list.size() - 1).add(curr.get(j));

                curr = new ArrayList<>();
                curr.add(words[i]);
                currRowLen = words[i].length();
                wordsPicked = 1;
            }
        }

        // Add last row to list
        if (!curr.isEmpty())
            list.add(new ArrayList<>(curr));

        for (int i = 0; i < list.size(); i++) {
            StringBuilder currWord = new StringBuilder();
            int currLen = 0;
            int totalWords = list.get(i).size();

            for (String w : list.get(i)) currLen += w.length();

            // Not the last row
            if (i != list.size() - 1) {

                if (totalWords == 1) {
                    currWord.append(list.get(i).get(0));

                    // Trailing Spaces if required
                    while (currWord.length() < maxWidth) currWord.append(" ");
                } 
                
                else {
                    int eqSpToBeDistributed = (maxWidth - currLen) / (totalWords - 1);
                    int extraSpaces = (maxWidth - currLen) % (totalWords - 1);

                    for (int ind=0 ; ind<totalWords ; ind++) {
                        currWord.append(list.get(i).get(ind));
                        
                        if(ind != totalWords-1){
                            // Equal Spaces between words
                            for (int j = 0; j < eqSpToBeDistributed; j++) currWord.append(" ");
                        }

                        // Extra Spaces if any
                        if (extraSpaces-- > 0) currWord.append(" ");
                    }
                }
            } 
            
            // last Row
            else {
                for (int ind = 0; ind < totalWords ; ind++) {
                    currWord.append(list.get(i).get(ind));
                    if (ind != totalWords - 1)
                        currWord.append(" ");
                }

                // Trailing Spaces if required
                while (currWord.length() < maxWidth) currWord.append(" ");
            }

            res.add(currWord.toString());
        }

        return res;

    }
}