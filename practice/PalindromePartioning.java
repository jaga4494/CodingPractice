import java.util.*;

public class PalindromePartioning {
    public static void main(String[] args) {
        // minNumberOfPartitions();

        String s = "nitik";
        int n= s.length();
        List<String> result = new ArrayList<>();
        boolean dp[][] = new boolean[n][n];
        partitionIntoPalindromes_2(s, 0, result, new StringBuilder(), dp);// using stringbuilder
        for(String r: result) {
            System.out.println(r);
        }


        // List<List<String>> result1 = new ArrayList<>();
        // partitionIntoPalindromes_1(s, 0, result1, new ArrayList<String>(), dp);
        // for(List<String> r: result1) {
        //     System.out.println(r);
        // }

        
    }

    private static void partitionIntoPalindromes_1(String s, int start, List<List<String>> result, List<String> curList,
            boolean[][] dp) {
                if(start >= s.length()) {
                    result.add(new ArrayList<>(curList));
                }

                for(int i=start;i<s.length();++i) {
            
                    if(s.charAt(start)==s.charAt(i) && (i-start <=2 || dp[start+1][i-1])) {
                        dp[start][i] = true;
                        curList.add(s.substring(start, i+1));
                        partitionIntoPalindromes_1(s, i+1, result, curList, dp);
                        curList.remove(curList.size()-1);
                    }
                }
    }

    private static void partitionIntoPalindromes_2(String s, int start, List<String> result, StringBuilder sb, boolean[][] dp) {
        if(start >= s.length()) {
            result.add(sb.toString());
            return;
        }
        

        for(int i=start;i<s.length();++i) {
            
            if(s.charAt(start)==s.charAt(i) && (i-start <=2 || dp[start+1][i-1])) {
                dp[start][i] = true;
                int len = sb.length();
                sb.append(" ");
                sb.append(s.substring(start, i+1));
                partitionIntoPalindromes_2(s, i+1, result, sb, dp);
                sb.setLength(len);
            }
        }
        
    }

    private static void minNumberOfPartitions() {
        String s = "nitik";
        int n = s.length();

        boolean p[][] = new boolean[n][n];
        int c[][] = new int[n][n];

        for (int i = 0; i < n; ++i) {
            c[i][i] = 0;
            p[i][i] = true;
        }

        for (int l = 2; l <= n; ++l) {
            for (int i = 0; i < n - l + 1; ++i) {
                int j = i + l - 1;

                if (l == 2) {
                    p[i][j] = s.charAt(i) == s.charAt(j);
                } else {
                    p[i][j] = (s.charAt(i) == s.charAt(j)) && p[i + 1][j - 1];
                }

                if (p[i][j] == true) { // add simply a count variable to count palindromic substrings
                    c[i][j] = 0;
                } else {
                    c[i][j] = s.length();
                    for (int k = i; k < j; ++k) {
                        c[i][j] = Math.min(c[i][j], c[i][k] + c[k+1][j] + 1);
                    }
                }
            }
        }

        System.out.println("min partitions = " + c[0][n - 1]);

    }
}
