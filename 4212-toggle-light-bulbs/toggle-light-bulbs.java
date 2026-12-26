class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        HashMap<Integer, Boolean> map = new HashMap<>();
        int n = bulbs.size();

        for(int i=0; i<n; i++){
            int curr = bulbs.get(i);
            if(map.containsKey(curr) && map.get(curr)){
                map.put(curr, false);
                continue;
            }
            map.put(curr, true);
        }

        List<Integer> ans = new ArrayList<>();

        for(int val : map.keySet()){
            if(map.get(val)){
                ans.add(val);
            }
        }

        Collections.sort(ans);
        return ans;
    }
}