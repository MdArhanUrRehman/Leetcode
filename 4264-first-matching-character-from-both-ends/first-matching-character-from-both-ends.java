class Solution {
    public int firstMatchingIndex(String s) {
        int n = s.length();

        for(int i=0; i<=n/2; i++){
            int firstChar = s.charAt(i);
            int secondChar = s.charAt(n-i-1);

            if(firstChar == secondChar){
                return i;
            }
        }

        return -1;
    }
}