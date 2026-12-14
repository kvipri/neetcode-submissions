class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
       Set<Integer> map = new HashSet<>();
        double current_val,previous_val;
        int fleet =1;
        
        Integer []indices = new Integer[position.length];
        
         for(int i =0 ;i<position.length;i++){
            indices[i] = i;
         }

         Arrays.sort(indices, (a,b) -> Integer.compare(position[b],position[a]));


        previous_val =  (double)(target - position[indices[0]])/speed[indices[0]];

        for(int i =1 ;i<position.length;i++){
            current_val =  (double)(target - position[indices[i]])/speed[indices[i]];

            if(current_val > previous_val){
                fleet ++;
                previous_val = current_val;
            }
        }
        return fleet;
    }
}
