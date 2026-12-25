/*
Problem Statement (3Sum)
Given an integer array nums, return all the triplets [nums[i], nums[j], nums[k]]
such that i != j, i != k, j != k and nums[i] + nums[j] + nums[k] == 0.
The answer must not contain duplicate triplets.

Input: nums = [-1,0,1,2,-1,-4]
Output: [[-1,-1,2],[-1,0,1]]
*/

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ThreeSum {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        Arrays.sort(nums);

        for (int i = 0; i < nums.length; i++) {
            if (i > 0 && nums[i] == nums[i-1]) {
                continue;
            }

            int j = i + 1;
            int k = nums.length - 1;

            while (j < k) {
                int total = nums[i] + nums[j] + nums[k];

                if (total > 0) {
                    k--;
                } else if (total < 0) {
                    j++;
                } else {
                    res.add(Arrays.asList(nums[i], nums[j], nums[k]));
                    j++;

                    while (nums[j] == nums[j-1] && j < k) {
                        j++;
                    }
                }
            }
        }
        return res;
    }

    // Example usage
    public static void main(String[] args) {
        ThreeSum solver = new ThreeSum();
        System.out.println(solver.threeSum(new int[] {-1, 0, 1, 2, -1, -4})); // [[-1, -1, 2], [-1, 0, 1]]
        System.out.println(solver.threeSum(new int[] {0, 1, 1}));             // []
        System.out.println(solver.threeSum(new int[] {0, 0, 0, 0}));          // [[0, 0, 0]]
    }

}

/*
 Time Complexity
- O(n^2) → Sorting takes O(n log n); for each i, the two pointers j and k scan the rest once.
 Space Complexity
- O(1) extra → Apart from the output list, only a few index variables are used
  (sorting may use O(log n) stack space).
*/
