/*
Problem Statement (Jump Game II)
You are given an integer array nums where each element represents the maximum jump length from that position.
- Initially, you are at the first index.
- Return the minimum number of jumps needed to reach the last index.
- The test cases are generated so that the last index is always reachable.

Input: nums = [2,3,1,1,4]
Output: 2
Explanation: Jump 1 step from index 0 to 1, then 3 steps to the last index.
*/

public class JumpGameII {
   public int jump(int[] nums) {
       int jumps = 0; // Number of jumps made
       int currentEnd = 0; // Farthest point reachable with current jumps
       int farthest = 0; // Farthest point reachable overall
       for (int i = 0; i < nums.length - 1; i++) {
           farthest = Math.max(farthest, i + nums[i]); // Update farthest reachable point
           if (i == currentEnd) { // If we reach the end of the current jump range
               jumps++; // Increment jump count
               currentEnd = farthest; // Update current range to farthest reachable
           }
       }
       return jumps;
   }

    // Example usage
    public static void main(String[] args) {
        JumpGameII game = new JumpGameII();
        System.out.println(game.jump(new int[] {2, 3, 1, 1, 4})); // 2
        System.out.println(game.jump(new int[] {2, 3, 0, 1, 4})); // 2
        System.out.println(game.jump(new int[] {1, 1, 1, 1}));    // 3
        System.out.println(game.jump(new int[] {0}));             // 0 (already at the last index)
    }

}

/*
 Time Complexity
- O(n) → One pass; each index widens the current jump window at most once.
 Space Complexity
- O(1) → Only three integer variables (jumps, currentEnd, farthest).
*/
