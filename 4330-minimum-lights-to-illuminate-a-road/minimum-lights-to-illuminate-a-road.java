class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int track[][] = new int[n][2];

        for(int i=0; i<n; i++){
            if(lights[i] > 0){
                int left = Math.max(0, i - lights[i]);
                int right = Math.min(n-1, i + lights[i]);

                track[left][0] += 1;
                track[right][1] += 1;

            }
        }

        int lightsUpdate[] = new int[n];

        int count = 0;
        for(int i=0; i<n; i++){
            count+=track[i][0];

            if(count > 0){
                lightsUpdate[i] = 1;
            }

            count-=track[i][1];
        }

        int ans = 0;

        for(int i=0; i<n; i++){
            if(lightsUpdate[i] == 0){
                if(i+1 < n && lightsUpdate[i+1] == 0){
                    ans++;
                    i+=2;
                }else{
                    ans++;
                    i++;
                }
            }
        }

        return ans;
    }
}