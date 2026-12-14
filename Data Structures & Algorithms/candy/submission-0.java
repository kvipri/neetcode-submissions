class Solution {
    public int candy(int[] ratings) {
        int i ;
        int[] candies = new int[ratings.length];
        Arrays.fill(candies, 1);

        for(i = 1 ; i < ratings.length ; i ++){
            if(ratings[i] > ratings[i-1]){
                candies[i] = candies[i-1] + 1;
            }
        }

        for(i = ratings.length - 2; i>=0 ; i--){
            if(ratings[i] > ratings[i+1]){
                candies[i] = Math.max(candies[i] , candies[i+1]+1);
            }
        }
        int total =0;
        for(int c: candies){
            total = total + c;
        }
        return total;
    }
}