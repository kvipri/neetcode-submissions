class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int n = nums1.length;
        int m = nums2.length;

          if(n> m){
            return findMedianSortedArrays(nums2, nums1);
        }

        int low = 0 , high = n;

        while(low <= high){
            //no.of ele in lt , rt halves
            int left_cut = low +( high -  low )/2;
            int right_cut = (m + n + 1 )/2 - left_cut;

            //last ele on lt of nums1
            int l1 = left_cut == 0 ? Integer.MIN_VALUE : nums1[left_cut - 1];
            //last ele on lt of nums2
            int l2 = right_cut == 0 ? Integer.MIN_VALUE : nums2[right_cut - 1];

            //first ele on rt of nums1
            int r1 = left_cut == n ? Integer.MAX_VALUE : nums1[left_cut];
            int r2 = right_cut == m ? Integer.MAX_VALUE : nums2[right_cut];

            if(l1 <= r2 && l2 <= r1){
                if((n+m)% 2 == 0){
                    //largest ele on left + smallest ele on right by 2
                    return (Math.max(l1, l2) + Math.min(r1, r2))/2.0;
                }else{
                    return Math.max(l1 , l2);
                }
            }else if( l1 > l2){
                high = left_cut - 1;
            }else{
                low = left_cut + 1;
            }
        }
        return 0.0;
    }
}
