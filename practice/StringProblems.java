import java.util.*;

public class StringProblems {
    static Set<String> set;
    public static void main(String[] args){
        substringsOfAString();

        // wordBreak1();// TRUE or FALSE

        String s = "catsanddog";
        String [] fav = new String[] {"cat", "cats", "and", "sand", "dog"};
        
        set = new HashSet<>(Arrays.asList(fav));

        List<List<String>> result = new ArrayList<>();
        List<String> curList = new ArrayList<>();

        // wordBreak2_2(s,0,s.length(),curList, result);
        // wordBreak2_1(s,curList, result);
        // for(List<String> str: result) {
        //     System.out.println(str);
        // }

        //write from note
        //wordBreak2_3();
        //concatenatedWords();
        
    }
    private static void substringsOfAString() {
        String s = "apple";
        int n = s.length();

        for(int i=0;i< n; ++i) {
            for(int j=0;j<=i; ++j) {
                String prefix = s.substring(j, i+1);
                System.out.print(prefix + "  ");
            }
            System.out.println();
        }

        System.out.println("**************************************");

        for(int i=0 ;i< n; ++i) {
            for(int j= i+1; j<=n; ++j) {
                String substr = s.substring(i,j);
                System.out.print(substr + " ");
            }
            System.out.println();
        }
    }
    private static void wordBreak1() {

        String s = "applepenapple";
        Set<String> set = new HashSet<>();
        set.add("apple");
        set.add("pen"); 

        int n = s.length();
        boolean dp[] = new boolean[n];

        //a
        //ap p
        //app pp p

        for(int i=0;i< s.length(); ++i) {
            for(int j=0;j<=i; ++j) {
                String prefix = s.substring(j, i+1);

                if(set.contains(prefix) && (j==0 || dp[j-1])) {
                    dp[i] = true;
                    break;
                }
            }
        }

        System.out.println("word can be formed or not: " + dp[n-1]);


    }

    public static void wordBreak2_1(String s, List<String> curList, List<List<String>> result) {
        if(s.length() <= 0) {
            result.add(new ArrayList<>(curList));
            return;
        }

        for(int i = 0; i< s.length(); ++i) {
            String prefix = s.substring(0, i +1);

            if(set.contains(prefix)) {
                String suffix = s.substring(i+1);
                curList.add(prefix);
                wordBreak2_1(suffix, curList, result);
                curList.remove(curList.size() -1);
            }

        }
    }

    public static void wordBreak2_2(String s, int start, int n, List<String> curList, List<List<String>> result) {
        if(start >= n) {
            result.add(new ArrayList<>(curList));
            return;
        }

        for(int i = start; i< n; ++i) {
            String prefix = s.substring(start, i +1);

            if(set.contains(prefix)) {
                curList.add(prefix);
                wordBreak2_2(s, i + 1, n, curList, result);// pass i+1 and not start+1 by mistake
                curList.remove(curList.size() -1);
            }

        }
    }
}