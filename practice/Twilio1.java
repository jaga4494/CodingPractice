import java.util.*;

public class Twilio1 {
    public static void main(String args[]) {

        String message = "Lorem ipsum dolor sit amet, consectetuer adipiscing elit. Aenean commodo ligula eget dolor. Aenean massa. Cum sociis natoque penatibus et magnis dis parturient montes, nascetur ridiculus mus. Donec quam felis, ultricies nec, pellentesque eu, pretium quis, sem. Nulla consequat massa quis enim. Donec pede justo, fringilla vel, aliquet nec, vulputate eget, arcu. In enim justo, rhoncus ut, imperdiet a, venenatis vitae, justo. Nullam dictum felis eu pede mollis pretium. Integer tincidunt. Cras dapibus. Vivamus elementum semper nisi. Aenean vulputate eleifend tellus. Aenean leo ligula, porttitor eu, consequat vitae, eleifend ac, enim. Aliquam lorem ante, dapibus in, viverra quis, feugiat a, tellus";
        for (String s : segments(message)) {
            System.out.println(s);
        }

    }

    public static List<String> segments(String message) {
        List<String> output = new ArrayList();

        // no need to segment the message
        if (message.length() < 160) {
            output.add(message);
            return output;
        }
        int maxPrefixLength = 155;

        int start = 0;
        int end = start + maxPrefixLength;

        while (end < message.length()) {
            // if segment falls between a word
            if (message.charAt(end) != ' ') {
                while (end >= start && message.charAt(end) != ' ') {
                    end--;
                }

            }
            else if(output.size()>0){
                end--;
                
            }

            System.out.println(message.charAt(end));
            System.out.println();

            output.add(message.substring(start, end + 1));
            start = end + 1;
            end = start + maxPrefixLength;

        }

        // add the left over string
        output.add(message.substring(start, message.length()));

        // Add suffix to each string.
        int n = output.size();
        for (int i = 0; i < n; ++i) {
            StringBuilder sb = new StringBuilder();
            sb.append(output.get(i));
            // sb.append(" ");
            sb.append("(");
            sb.append(i + 1);

            sb.append("/");
            sb.append(n);
            sb.append(")");

            output.set(i, sb.toString());
        }

        return output;
    }

    public static long kSub(int k, List<Integer> nums) {
        // Write your code here
            long count =0, sum = 0;
            Map<Long, Integer> freq = new HashMap<>();
            
            // if sum value happens to be 0 in below loop, there is one subarray
            // to be counted. So initialize as 1
            freq.put(Long.valueOf(0), 1);
            
            for(int num: nums) {
                sum = (sum + num) % k; // we are calculating the remainders.
                
                // if same remainder is encountered, we can form required subarray with 
                // previous encounters of same remainder
                count += freq.getOrDefault(sum, 0);
                
                // just increase the frequency of remainder
                freq.put(sum, freq.getOrDefault(sum, 0) + 1);
            }
            
            return count;
        }
}
