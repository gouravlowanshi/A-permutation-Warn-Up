import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        
        // Fast input lene ka tarika
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        // Kitne test cases hain
        int t = Integer.parseInt(br.readLine().trim());
        
        // Output store karne ke liye
        StringBuilder sb = new StringBuilder();
        
        // Har test case ke liye loop chalao
        while (t-- > 0) {
            
            // n lo input mein se
            long n = Long.parseLong(br.readLine().trim());
            
            // Formula lagao → ye tune samjha tha!
            long answer = (n * n) / 4 + 1;
            
            // Answer copy mein likh do
            sb.append(answer).append("\n");
        }
        
        // Sab ek baar print karo
        System.out.print(sb);
    }
}
