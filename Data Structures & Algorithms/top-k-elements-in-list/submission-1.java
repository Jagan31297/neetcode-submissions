class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> numFrequency = new HashMap<>();
        for(int num: nums){
            numFrequency.put(num, numFrequency.getOrDefault(num, 0) + 1);
        }
        List<Integer> keys = new ArrayList<>(numFrequency.keySet());
        keys.sort((a, b) -> Integer.compare(numFrequency.get(b), numFrequency.get(a)));
        return keys.subList(0, k).stream().mapToInt(Integer::intValue).toArray();
    }
}
