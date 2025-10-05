import java.util.*;

public class DP {
    static int MOD = 1000000007;

    public static void main(String args[]) {
        // longestRepeatingAndNonOverlapingSubstring();
        // longestIncreasingSubsequence();
        // russianEnvelope(); // 354 leetcode
        // longestStringChain(); // 1048 leetcode
        // minNumberOfOperationsToConvertOneStringToAnother(); // 72 leetcode
        // possibleWaysOfDiceRolls(); // 1155 leetcode
        // numberOfPhoneNumbersOfLengthN(); // 935 Kinght Dialer Leetcode
        System.out.println(greatestSumModulus3(new int[]{3,6,5,1,8}, 0, 0, new HashMap<String, Integer>()));

    }

    private static int greatestSumModulus3(int[] a, int index, int remainder, Map<String, Integer> map) {
        if(index >= a.length) {
            return (remainder == 0) ? 0 : Integer.MIN_VALUE;
        }

        String key = index + "_" + remainder;
        if(map.containsKey(key)) return map.get(key);

        int sum = Math.max(a[index] + greatestSumModulus3(a, index + 1, (remainder + a[index]) % 3, map), 
                greatestSumModulus3(a, index + 1, remainder, map));

        map.put(key, sum);

        return sum;
    }

    private static void numberOfPhoneNumbersOfLengthN() {
        int n = 4;
        int count = 0;
        Map<String, Integer> map = new HashMap<>();
        for (int i = 0; i < 4; ++i) {
            for (int j = 0; j < 3; ++j) {
                count += numberOfPhoneNumbersOfLengthNHelper(i, j, n, map) % MOD;
            }
        }
        System.out.println("number of number " + count);
    }

    // knight dialer
    private static int numberOfPhoneNumbersOfLengthNHelper(int i, int j, int n, Map<String, Integer> map) {
        if(i<0 || j<0 || i>=4 || j>=3 || (i ==3 && j != 1)) return 0;

        if(n == 1) return 1;
        
        String key = n + "_" + i + "_" + j;
        if(map.containsKey(key)) return map.get(key);

        int count = 0; 
        count += numberOfPhoneNumbersOfLengthNHelper(i-1, j-2, n-1, map) % MOD;
        count += numberOfPhoneNumbersOfLengthNHelper(i-1, j+2, n-1, map) % MOD;
        count += numberOfPhoneNumbersOfLengthNHelper(i-2, j-1, n-1, map) % MOD;
        count += numberOfPhoneNumbersOfLengthNHelper(i-2, j+1, n-1, map) % MOD;
        count += numberOfPhoneNumbersOfLengthNHelper(i+1, j-2, n-1, map) % MOD;
        count += numberOfPhoneNumbersOfLengthNHelper(i+1, j+2, n-1, map) % MOD;
        count += numberOfPhoneNumbersOfLengthNHelper(i+2, j-1, n-1, map) % MOD;
        count += numberOfPhoneNumbersOfLengthNHelper(i+2, j+1, n-1, map) % MOD;

        count = count % MOD;
        map.put(key, count);
        return count;
    }

    private static void possibleWaysOfDiceRolls() {

        Map<String, Integer> map = new HashMap<>();
        System.out.println("possible ways = " + possibleWaysOfDiceRollsHelper(2, 6, 7, map));
    }

    private static int possibleWaysOfDiceRollsHelper(int d, int f, int target, Map<String, Integer> map) {
        if (d * f < target || d > target)
            return 0;

        if (d == 1)
            return (target <= f) ? 1 : 0;

        String key = d + "_" + f + "_" + target;
        if (map.containsKey(key))
            return map.get(key);

        int ways = 0;
        for (int i = f; i > 0; --i) {
            ways += possibleWaysOfDiceRollsHelper(d - 1, f, target - i, map) % (MOD);
        }

        map.put(key, ways);
        return ways;
    }

    private static void minNumberOfOperationsToConvertOneStringToAnother() {
        String word1 = "horse";
        String word2 = "ros";
        int m = word2.length();
        int n = word1.length();

        int dp[][] = new int[m + 1][n + 1];

        for (int i = 1; i <= n; ++i) {
            dp[0][i] = i;
        }

        for (int i = 1; i <= m; ++i) {
            for (int j = 1; j <= n; ++j) {
                if (word2.charAt(i - 1) == word1.charAt(j - 1)) {
                    dp[i][j] = dp[i - 1][j - 1];
                } else {
                    dp[i][j] = 1 + Math.min(dp[i - 1][j], Math.min(dp[i - 1][j - 1], dp[i][j - 1]));
                }
            }
        }

        System.out.println("min num of operation " + dp[m][n]);
    }

    private static void longestStringChain() {
        List<String> words = new ArrayList<>(Arrays.asList("a", "b", "bca", "ba", "bda", "bdca", "bdcxx"));

        Map<String, Integer> map = new HashMap<>();
        int maxLength = 0;

        for (String word : words) {
            map.put(word, 1);
            for (int i = 0; i < word.length(); ++i) {
                StringBuilder sb = new StringBuilder(word);
                String next = sb.deleteCharAt(i).toString();

                if (map.containsKey(next) && map.get(next) + 1 > map.get(word)) {
                    map.put(word, map.get(next) + 1);
                }
            }
            maxLength = Math.max(maxLength, map.get(word));

        }
        System.out.println("max chain length " + maxLength);

    }

    private static void russianEnvelope() {

        int a[][] = new int[][] { { 5, 4 }, { 6, 4 }, { 6, 7 }, { 2, 3 } };
        int n = a.length;
        Arrays.sort(a, (x, y) -> {
            if (x[0] == y[0])
                return y[1] - x[1];
            return x[0] - y[0];
        });

        int dp[] = new int[n];
        int maxLen = 1;

        Arrays.fill(dp, 1);

        for (int i = 0; i < n; ++i) {
            for (int j = 0; j < i; ++j) {
                if (a[i][0] > a[j][0] && a[i][1] > a[j][1]) {
                    dp[i] = Math.max(dp[i], dp[j] + 1);

                }
            }
            maxLen = Math.max(maxLen, dp[i]);
        }
        System.out.println("max number of envelopes " + maxLen);

    }

    private static void longestIncreasingSubsequence() {
        int a[] = new int[] { -1, 3, 2, 4 };
        int n = a.length;
        int dp[] = new int[n];
        int maxLen = 1;

        Arrays.fill(dp, 1);

        for (int i = 0; i < n; ++i) {
            for (int j = 0; j < i; ++j) {
                if (a[i] > a[j]) {
                    dp[i] = Math.max(dp[i], dp[j] + 1);
                }
            }
            maxLen = Math.max(maxLen, dp[i]);
        }

        System.out.println("longest inc subsequence is " + maxLen);
    }

    private static void longestRepeatingAndNonOverlapingSubstring() {
        String a = "aaaaa"; // o/p aa ie 2
        int n = a.length();
        int dp[][] = new int[n + 1][n + 1];
        int maxLen = 0, index = 0;

        for (int i = 1; i <= n; ++i) {
            for (int j = 1; j <= n; ++j) {
                if (a.charAt(i - 1) == a.charAt(j - 1) && (j - i > dp[i - 1][j - 1])) {
                    dp[i][j] = 1 + dp[i - 1][j - 1];
                    index = Math.max(index, i);
                    maxLen = Math.max(maxLen, dp[i][j]);
                } else {
                    dp[i][j] = 0;
                }

            }
        }
        if (maxLen != 0) {
            System.out.println("index is " + index); // 3
            System.out.println("max len is " + maxLen + " and string is " + a.substring(index - maxLen + 1, index + 1)); // (2,
                                                                                                                         // 4)
        } else {
            System.out.println("No matching string");
        }

    }
}
