class Solution {
    public String decodeString(String s) {
        Stack<String> st = new Stack();
        StringBuilder curr = new StringBuilder();
        int num = 0;

        for(char ch : s.toCharArray()){
            if(ch == '['){
                if(curr.length() != 0) st.push(curr.toString());
                if(num != 0) st.push(num+"");

                curr = new StringBuilder();
                num = 0;
                st.push("[");
            }
            else if(ch == ']'){
                st.pop(); // Remove open for current level

                while(!st.isEmpty() && !st.peek().equals("[")){
                    if(Character.isDigit(st.peek().charAt(0))){
                        int freq = Integer.parseInt(st.pop());

                        String prev = curr.toString();
                        curr = new StringBuilder();

                        for(int i=0 ; i<freq ; i++) curr.append(prev);
                    }
                    else{
                        String prev = curr.toString();
                        curr = new StringBuilder(st.pop());
                        curr.append(prev);
                    }
                }
            }
            else if(Character.isDigit(ch)){
                if(curr.length() != 0) st.push(curr.toString());
                curr = new StringBuilder();

                num = num*10 + (ch - '0');
            }
            else{
                curr.append(ch);
            }
        }

        return curr.toString();
    }
}