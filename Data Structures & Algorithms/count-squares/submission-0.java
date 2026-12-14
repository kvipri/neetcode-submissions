class CountSquares {
    Map<String , Integer> map;

    public CountSquares() {
        map = new HashMap<>();
    }
    
    public void add(int[] point) {
        String key = point[0] + "," + point[1] ;
        map.put(key , map.getOrDefault(key,0)+1);
    }
    
    public int count(int[] point) {
        int x = point[0];
        int y = point[1];

        int res = 0;

        for(String key : map.keySet()){
            String[] parts = key.split(",");
            int freq = map.get(key);

            int x1 = Integer.parseInt(parts[0]);
            int y1 = Integer.parseInt(parts[1]);

            if(x == x1 || y == y1){
                int d = y1 - y ;

                if(d == 0) continue;

                int r1 = map.getOrDefault((x + d)+","+y , 0);
                int r2 = map.getOrDefault((x + d)+","+y1 , 0);

                int l1 = map.getOrDefault((x-d) + "," +y ,0);
                int l2 = map.getOrDefault((x-d) + "," +y1 ,0);

                res = res + (l1*l2*freq) + (r1*r2*freq);
            }
        }
        return res;
        
    }
}
