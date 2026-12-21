/*
Problem Statement (Egg Dropping Puzzle)
You are given:
- k identical eggs.
- A building with n floors (numbered 1 to n).
There is a critical floor f (0 <= f <= n) such that:
- An egg dropped from any floor above f breaks.
- An egg dropped from floor f or below does not break.
A broken egg cannot be used again. An egg that survives can be reused.
Goal:
Find the minimum number of drops (moves) needed, in the worst case,
to find the value of f with certainty.
Example:
- k = 2, n = 10  -> 4 drops
- k = 2, n = 100 -> 14 drops
 */


public class EggDrop {

    // Approach 1: Classic DP (easy to understand)
    // dp[e][f] = minimum drops needed with e eggs and f floors.
    // Drop from floor x:
    //   - egg breaks   -> check the x - 1 floors below with e - 1 eggs
    //   - egg survives -> check the f - x floors above with e eggs
    // Take the worse of the two cases (+1 for this drop), then pick the best x.
    static int eggDropClassic(int k, int n) {
        int[][] dp = new int[k + 1][n + 1];

        // With 1 egg we must try every floor one by one
        for (int f = 0; f <= n; f++) {
            dp[1][f] = f;
        }

        for (int e = 2; e <= k; e++) {
            for (int f = 1; f <= n; f++) {
                dp[e][f] = Integer.MAX_VALUE;
                for (int x = 1; x <= f; x++) {
                    int worst = 1 + Math.max(dp[e - 1][x - 1], dp[e][f - x]);
                    dp[e][f] = Math.min(dp[e][f], worst);
                }
            }
        }
        return dp[k][n];
    }

    // Approach 2: Optimal DP (flip the question)
    // Instead of "how many drops for n floors?", ask
    // "with m drops and e eggs, how many floors can we fully check?"
    // floors[e] = floors[e - 1] + floors[e] + 1
    //   floors[e - 1] -> floors below (egg broke, one egg less)
    //   floors[e]     -> floors above (egg survived)
    //   + 1           -> the floor we dropped from
    // Keep adding drops until we can cover all n floors.
    static int eggDropOptimal(int k, int n) {
        int[] floors = new int[k + 1];
        int moves = 0;

        while (floors[k] < n) {
            moves++;
            // Go from k down to 1 so floors[e - 1] still holds the previous move's value
            for (int e = k; e >= 1; e--) {
                floors[e] = floors[e - 1] + floors[e] + 1;
            }
        }
        return moves;
    }

    public static void main(String[] args) {
        int[][] tests = {{1, 10}, {2, 10}, {2, 36}, {2, 100}, {3, 14}};

        for (int[] t : tests) {
            int k = t[0], n = t[1];
            System.out.println("Eggs = " + k + ", Floors = " + n
                    + " -> Minimum drops = " + eggDropClassic(k, n)
                    + " (classic), " + eggDropOptimal(k, n) + " (optimal)");
        }
    }
}
/*
 Complexity Analysis
- Approach 1 (Classic DP):
- Time Complexity: O(k * n^2) -> for every (eggs, floors) pair we try every floor x.
- Space Complexity: O(k * n) -> 2D DP table.
- Approach 2 (Optimal DP):
- Time Complexity: O(k * m), where m is the answer (minimum drops).
  Each move updates k values. m <= n, and m is only about log2(n) when there are enough eggs.
- Space Complexity: O(k) -> one array of size k + 1.
*/
