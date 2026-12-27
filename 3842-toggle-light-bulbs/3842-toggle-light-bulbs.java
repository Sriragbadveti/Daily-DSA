class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> arr) {
        
        Map<Integer , Boolean> map = new HashMap<>();

        for(int i = 0 ; i < arr.size() ; i++){
            int num = arr.get(i);

            if(map.containsKey(num)){
                map.put(num , !map.get(num));  // proper toggle
            }else{
                map.put(num , true);
            }
        }

        List<Integer> result = new ArrayList<>();

        for (Map.Entry<Integer, Boolean> entry : map.entrySet()) {
            if (entry.getValue()) {
                result.add(entry.getKey());
            }
        }

        Collections.sort(result);

        return result;
    }
}