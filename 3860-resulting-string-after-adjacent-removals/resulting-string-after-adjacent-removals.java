class Solution {
    public String resultingString(String s) {
        int n = s.length();
        Stack<Character> st = new Stack<>();

        for(int i = 0; i < n; i++){
            char ch = s.charAt(i);

            if(!st.isEmpty()){
                char prev = st.peek();

                if((ch == 'a' && prev == 'z') || 
                   (ch == 'z' && prev == 'a') ||
                   Math.abs(ch - prev) == 1){

                    st.pop();
                    continue;
                }
            }

            st.push(ch);
        }

        StringBuilder ans = new StringBuilder();

        while(!st.isEmpty()){
            ans.append(st.pop());
        }

        return ans.reverse().toString();
    }
}