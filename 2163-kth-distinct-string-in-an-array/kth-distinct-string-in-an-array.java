class Solution {
    public String kthDistinct(String[] arr, int k) {
        int n = arr.length;
        HashMap<String, Integer> map = new HashMap<>();

        for(int i=0; i<n; i++){
            String s = arr[i];
            map.put(s, map.getOrDefault(s, 0) +1);
        }

        for(int i=0; i<n; i++){
            String s = arr[i];
            if(map.get(s) == 1){
                k--;
            }

            if(k == 0){
                return s;
            }
        }

        return "";
    }
}