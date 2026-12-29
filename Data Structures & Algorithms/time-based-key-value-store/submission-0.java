class TimeMap {
    Map<String, List<Pair<Integer, String>>> map;

    public TimeMap() {
        this.map = new HashMap<>();
    }
    
    public void set(String key, String value, int timestamp) {
        List<Pair<Integer, String>> list = map.getOrDefault(key, new ArrayList<>());
list.add(new Pair<>(timestamp, value));
map.put(key, list);
    }
    
    public String get(String key, int timestamp) {
        List<Pair<Integer, String>> list = map.getOrDefault(key, new ArrayList<>());
        if(list.size() == 0){
            return "";
        }
        int l = 0;
        int r = list.size()-1;
        String result = "";
        while(l<=r){
            int m = l + ((r-l)/2);
            int k = list.get(m).getKey();
            if(timestamp >= k){
                result = list.get(m).getValue();
                l = m + 1;
            }
            else{
                r = m - 1;
            }
        }
        return result;
    }

    private static class Pair<K,V>{
        private final K key;
        private final V value;
        public Pair(K key, V value){
            this.key = key;
            this.value = value;
        }

        public V getValue(){
            return this.value;
        }

        public K getKey(){
            return this.key;
        }
    }
}
