import java.util.*;

public class Expedia1 {

    public static List<String> deviceNamesSystem(List<String> devicenames) {
        // Write your code here
        Map<String, Integer> map = new HashMap<>();
        List<String> result = new ArrayList<>();

        for (String s : devicenames) {
            if (map.containsKey(s)) {
                int value = map.get(s);
                result.add(s + value);
                map.put(s, value + 1);

            } else {
                map.put(s, 1);
                result.add(s);
            }
        }

    }

    public static void scatterPalindrome(List<String> strToEvaluate) {

        List<List<String>> result = new ArrayList<>();

        for (String s : strToEvaluate) {
            List<String> scattersOfAString = new ArrayList<>();
            // countScatterPalindromeSubstring(s, 0, new StringBuilder(), scattersOfAString);


            //same as word break just that we do not check against a dict here. so all possible divisions
            allPossibleWaysToDivideAString(s, 0, new StringBuilder(), scattersOfAString, result);// working


            // allSubStringsOfAString(s, 0, "", scattersOfAString);
            // for(String i : scattersOfAString) {
            //     System.out.print(i + " ");
            // }
            System.out.println();
            System.out.println(result.size());
        }


    }

    private static void allSubStringsOfAString(String s, int start, String sb,
            List<String> scattersOfAString) {

        if (sb.length() >= s.length()) {
            System.out.print(sb.toString() + " ");
            scattersOfAString.add(sb.toString());
        }


        for (int i = start; i < s.length(); ++i) {

            String prefix = s.substring(start, i + 1);
            scattersOfAString.add(prefix);
            
            allSubStringsOfAString(s, i + 1, prefix, scattersOfAString);
            scattersOfAString.remove(scattersOfAString.size() - 1);
        }
    }

    private static void allPossibleWaysToDivideAString(String s, int start, StringBuilder sb,
            List<String> scattersOfAString, List<List<String>> result) {

        if (start >=  s.length() ) {
            result.add(new ArrayList<>(scattersOfAString));
            System.out.println(scattersOfAString);
        }


        for (int i = start; i < s.length(); ++i) {
            
            String prefix = s.substring(start, i + 1);
            scattersOfAString.add(prefix);
            
            allPossibleWaysToDivideAString(s, i + 1, sb, scattersOfAString, result);
            scattersOfAString.remove(scattersOfAString.size() - 1);
        }
    }

    private static void countScatterPalindromeSubstring(String s, int start, StringBuilder sb,
            List<String> scattersOfAString) {

        if (sb.length() > 0 && isValid(sb.toString())) {
            scattersOfAString.add(sb.toString());
            
        }


        for (int i = start; i < s.length(); ++i) {
            

            // if below added, o/p conatins unique anagram substring or scatter palindromes
            // StringBuilder prefix = new StringBuilder();
            // prefix.append(sb).append(s.charAt(i));
            
            // if(scattersOfAString.contains(prefix.toString())) continue;
            
            sb.append(s.charAt(i));
            System.out.print(sb.toString() + " ");
            countScatterPalindromeSubstring(s, i + 1, sb, scattersOfAString);
            sb.deleteCharAt(sb.length() - 1);
        }
    }

    

    private static boolean isValid(String s) {
        int[] count = new int[26];
        for (char c : s.toCharArray()) {
            count[c - 'a']++;
        }
        int total = 0;
        for (int i = 0; i < count.length; i++) {
            if (count[i] % 2 == 1)
                total++;
        }
        return total < 2;
    }

    public static void main(String args[]) {
        String s = "aabb";// a aa aab aabb a ab abb b bb b
        List<String> list = new ArrayList<>();
        list.add(s);
        scatterPalindrome(list);
        // for (Integer i : res) {
        //     System.out.println(i + " ");
        // }
    }
}
