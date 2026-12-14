class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {
        int totalGas = 0,currentGas = 0,totalCost = 0, start =0;

        for(int i = 0 ; i< gas.length ; i++){
            totalGas = totalGas + gas[i];
            totalCost = totalCost + cost[i];

            currentGas = currentGas + gas[i]- cost[i];
            if(currentGas < 0){
                currentGas = 0;
                start =  i + 1;
            }
        }
        return totalGas >= totalCost ? start : -1 ;
    }
}
