class TimeMap {
    Map<String,List<Time>> map ;

    class Time{
        int timestamp;
        String value;

        Time(int timestamp, String value){
            this.timestamp = timestamp;
            this.value = value;
        }
    }

    public TimeMap() {
        map = new HashMap<>();
    }
    
    public void set(String key, String value, int timestamp) {
        map.putIfAbsent(key,new ArrayList<>());
        map.get(key).add(new Time(timestamp, value));
        
    }
    
    public String get(String key, int timestamp) {

        if (!map.containsKey(key)) {
            return "";
        }

       List<Time> list = map.get(key);
        
        int left = 0, right = list.size()-1;
        String res = "";

        while(left <= right){
            int mid =(left + right)/2;

            if(list.get(mid).timestamp <= timestamp){
                res = list.get(mid).value ;
                left = mid + 1 ;
            }else{
                right = mid - 1;
            }
        }

        return res;
    }
}
