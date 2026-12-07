// class Solution {
//     public int majorityElement(int[] nums) {

//         int candidate = 0;
//         int count = 0;

//         for (int num : nums) {

//             if (count == 0) {
//                 candidate = num;
//             }

//             if (num == candidate) {
//                 count++;
//             } else {
//                 count--;
//             }
//         }

//         return candidate;
//     }
// }
import java.util.*;
class Solution {
    public int majorityElement(int[] nums) {

        HashMap<Integer, Integer> map = new HashMap<>();

        for ( int num: nums ) {
            
            if ( !map.containsKey(num) ) {
                map.put(num, 1);

            } else {
                map.put(num, map.get(num) + 1);
            }
        }

        for ( int i=0; i<nums.length; i++) {
            if ( map.get( nums[i] ) > nums.length/2 ) {
                return nums[i];
            }
        }

        return -1;
    }
}