class Solution {
    public int minimumBuckets(String hamsters) {
        char []ham = hamsters.toCharArray();
        int n = ham.length;
        int cnt = 0;

        for(int i=0; i<n; i++){
            if(ham[i] == 'H'){
                if(i - 1 >=0 && ham[i-1] == 'D'){
                    continue;
                }else if(i + 1 < n && ham[i+1] == '.'){
                    ham[i+1] = 'D';
                    cnt++;
                }else if(i - 1 >= 0 && ham[i-1] == '.'){
                    ham[i-1] = 'D';
                    cnt++;
                }else{
                    return -1;
                }
            }
        }

        return cnt;
    }
}