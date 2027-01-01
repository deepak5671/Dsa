<p align="center">
  <img src="./assets/banner.svg" width="100%" alt="DSA in Java: classic interview problems with statement, approach and complexity" />
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Java-08070D?style=for-the-badge&logo=openjdk&logoColor=FBBF24" alt="Java" />
  <img src="https://img.shields.io/badge/Problems-21-08070D?style=for-the-badge&labelColor=08070D&color=F472B6" alt="21 problems" />
  <img src="https://img.shields.io/badge/Topics-Arrays_·_Greedy_·_DP_·_Strings-08070D?style=for-the-badge&labelColor=08070D&color=FBBF24" alt="Topics" />
</p>

Java solutions to classic data structures and algorithms problems. Every file starts with the **problem statement**, then the **solution** with a runnable `main` method, and ends with notes on **time and space complexity**.

## 📚 Problems

### Arrays, greedy and two pointers

| # | Problem | Technique | Time | Code |
|:-:|---|---|:-:|:-:|
| 1 | Maximum subarray sum (Kadane's algorithm) | Dynamic programming | `O(n)` | [kadane_algo.java](arrays/kadane_algo.java) |
| 2 | Best time to buy and sell stock I | Single pass, track minimum price | `O(n)` | [buy_and_sell_stocks1.java](arrays/buy_and_sell_stocks1.java) |
| 3 | Jump Game I | Greedy, farthest reachable index | `O(n)` | [JumpGame.java](arrays/JumpGame.java) |
| 4 | Majority element | Boyer–Moore voting | `O(n)` | [majorityelement.java](arrays/majorityelement.java) |
| 5 | Sort 0s, 1s and 2s (Dutch National Flag) | Three pointers, in place | `O(n)` | [dnf.java](arrays/dnf.java) |
| 6 | Trapping rain water | Two pointers | `O(n)` | [trapping_rain_water.java](arrays/trapping_rain_water.java) |
| 7 | Missing number in `[0, n-1]` | Sum formula | `O(n)` | [MissingNumberFinder.java](arrays/MissingNumberFinder.java) |
| 8 | Find the duplicate number | XOR | `O(n)` | [FindDuplicateXOR.java](arrays/FindDuplicateXOR.java) |
| 9 | Maximum overlapping intervals | Sort events, then sweep | `O(n log n)` | [IntervalOverlap.java](arrays/IntervalOverlap.java) |
| 10 | Painter's partition | Binary search on the answer | `O(n log S)` | [painter_partition.java](arrays/painter_partition.java) |
| 11 | 3Sum (triplets that sum to zero) | Sort, then two pointers | `O(n²)` | [ThreeSum.java](arrays/ThreeSum.java) |
| 12 | Jump Game II (minimum jumps) | Greedy, expand the jump window | `O(n)` | [JumpGameII.java](arrays/JumpGameII.java) |

### Dynamic programming

| # | Problem | Technique | Time | Code |
|:-:|---|---|:-:|:-:|
| 13 | Coin change (minimum coins) | Bottom-up DP | `O(amount × coins)` | [coin_change.java](arrays/coin_change.java) |
| 14 | 0/1 knapsack | 2D DP table | `O(n × W)` | [knapsack.java](arrays/knapsack.java) |
| 15 | Matrix chain multiplication | Interval DP | `O(n³)` | [MatrixChainMultiplication.java](arrays/MatrixChainMultiplication.java) |
| 16 | Longest common subsequence | 2D DP table | `O(m × n)` | [LongestCommonSubsequence.java](strings/LongestCommonSubsequence.java) |
| 17 | Egg dropping puzzle | DP, then optimal "floors covered in m moves" DP | `O(k × m)` | [EggDrop.java](arrays/EggDrop.java) |

### Strings

| # | Problem | Technique | Time | Code |
|:-:|---|---|:-:|:-:|
| 18 | Pattern search (KMP) | LPS / prefix function | `O(n + m)` | [kmp_algorithm.java](strings%20/kmp_algorithm.java) |

### Graphs

| # | Problem | Technique | Time | Code |
|:-:|---|---|:-:|:-:|
| 19 | Single-source shortest path | Dijkstra with a min-heap | `O((V+E) log V)` | [Dijkstra.java](graphs/Dijkstra.java) |
| 20 | Shortest path with negative weights | Bellman-Ford, with negative cycle check | `O(V × E)` | [BellmanFord.java](graphs/BellmanFord.java) |
| 21 | Disjoint Set Union (Union-Find) | Path compression + union by size | `O(α(n))` per op | [DSU.java](graphs/DSU.java) |

## ▶️ Run a solution

You only need a JDK (Java 8 or newer).

```bash
git clone https://github.com/deepak5671/Dsa.git
cd Dsa/arrays
javac kadane_algo.java
java kadane_algo
# Maximum Subarray Sum is: 7
```

Each file has its own `main` method with sample input, so you can run any of them the same way.

---

<p align="center">
  Made by <a href="https://github.com/deepak5671"><b>Deepak Kumar</b></a> ·
  <a href="https://www.linkedin.com/in/deepak-kumar-937166269/">LinkedIn</a> ·
  <a href="https://leetcode.com/u/Deepak_3301">LeetCode</a> ·
  <a href="https://www.codechef.com/users/deepak183654">CodeChef</a>
</p>
