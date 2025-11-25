import java.util.Arrays;

public class DP {
    public static void main(String[] args) {
//        System.out.println(fib(100));
//        System.out.println(bin(3, 2));
//        System.out.println(bin2(3, 2));
        System.out.println(fib(25));
        fibP(10);
        System.out.println(fibP1(10));
        System.out.println(climbStairs(5));
        System.out.println(tri(25));
        bin22(3, 2);
        System.out.println(Arrays.toString(countBits(5)));
        System.out.println(maxRepeating("ababc", "ab"));
        System.out.println(maxRepeating2("ababc", "ab"));

    }


    // Top Bottom fibonacci int
    public static int fib(int n) {
        if (n == 1) return 1;
        if (n == 0) return 0;
        int[] dp = new int[n + 1];
        boolean[] vis = new boolean[n + 1];
        if (vis[n])
            return dp[n];
        dp[n] = fib(n - 1) + fib(n - 2);
        vis[n] = true;
        return dp[n];
    }


    //bottom up fibonacci void
    public static void fibP(int n) {
        long[] fib2 = new long[100];
        fib2[0] = 0;
        fib2[1] = 1;
        for (int i = 2; i < fib2.length; i++) {
            fib2[i] = fib2[i - 1] + fib2[i - 2];
        }
        System.out.println(fib2[n]);
    }

    //bottom up fibonacci int
    public static int fibP1(int n) {
        if (n == 0) return 0;
        if (n == 1) return 1;
        int[] a = new int[n + 1];
        a[0] = 0;
        a[1] = 1;
        for (int i = 2; i < a.length; i++) {
            a[i] = a[i - 1] + a[i - 2];
        }
        return a[n];
    }

    public static int tri(int n) {
        if (n == 0) return 0;
        if (n == 1 || n == 2) return 1;
        int[] a = new int[n + 1];
        a[0] = 0;
        a[1] = 1;
        a[2] = 1;
        for (int i = 3; i < a.length; i++) {
            a[i] = a[i - 1] + a[i - 2] + a[i - 3];
        }
        return a[n];
    }

    //Bottom up DP binomial coefficient
    public static int bin2(int n, int k) {
        int[][] C = new int[n + 1][k + 1];
        for (int i = 0; i <= n; i++) {
            for (int j = 0; j <= Math.min(i, k); j++) {
                if (j == 0 || j == i) {
                    C[i][j] = 1;
                } else C[i][j] = C[i - 1][j - 1] + C[i - 1][j];
            }
        }
        return C[n][k];

    }

    //Binomial coefficient recursive
    public static int bin(int n, int k) {
        if (k == 0 || k == n) return 1;
        return bin(n - 1, k - 1) + bin(n - 1, k);
    }

    // calculate number of steps to reach the top of stairs
    public static int climbStairs(int n) {
        if (n == 1 || n == 0) return 1;
        int[] dp = new int[n + 1];
        dp[0] = 1;
        dp[1] = 1;
        for (int i = 2; i <= n; i++) {
            dp[i] = dp[i - 1] + dp[i - 2];
        }
        return dp[n];
    }

    // return the minimum cost to reach the stairs
    public int minCostClimbingStairs(int[] cost) {
        int n = cost.length;
        int[] dp = new int[n + 1];
        dp[0] = cost[0];
        dp[1] = cost[1];
        for (int i = 2; i < n; i++) {
            dp[i] = Math.min(dp[i - 1], dp[i - 2]) + cost[i];
        }
        return Math.min(dp[n - 1], dp[n - 2]);
    }

    //binomial coefficient void
    public static void bin22(int n, int k) {
        int[][] dd = new int[n + 1][k + 1];
        for (int i = 0; i <= n; i++) {
            for (int j = 0; j <= Math.min(i, k); j++) {
                if (j == 0 || j == i) {
                    dd[i][j] = 1;
                } else dd[i][j] = dd[i - 1][j - 1] + dd[i - 1][j];
            }
        }
        System.out.println(dd[n][k]);
    }

    //count 1's in the binary number
    public static int[] countBits(int n) {
        int[] count = new int[n + 1];
        for (int i = 0; i <= n; i++) {
            if (i % 2 == 0) {
                count[i] = count[i / 2];
            } else {
                count[i] = count[i / 2] + 1;
            }
        }
        return count;

    }

    //iterative return number of repeating word in sequence
    public static int maxRepeating(String sequence, String word) {
        int k = 0;
        StringBuilder repeating = new StringBuilder(word);
        while (sequence.contains(repeating.toString())) {
            k++;
            repeating.append(word);
        }
        return k;
    }

    //DP return number of repeating word in sequence
    public static int maxRepeating2(String sequence, String word) {
        int n = sequence.length();
        int m = word.length();
        if (m > n) return 0;
        int k = 0;
        int[] dp = new int[n + 1];
        for (int i = m; i <= n; i++) {
            String s = sequence.substring(i - m, i);
            if (s.equals(word)) {
                dp[i] = dp[i - m] + 1;
                k = Math.max(k, dp[i]);
            }
        }
        return k;
    }


}
