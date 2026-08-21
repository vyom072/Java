import java.util.Scanner;

public class factorialInput {
    public static void main(String args[]) {
        int n;
        // int n = Integer.parseInt(args[0]); // This is for command line arguments
       Scanner scan = new Scanner(System.in);
        n = scan.nextInt();
        int fact = 1;
        for(int i=1;i<=n;i++)
        {
            fact *= i;
        }
        System.out.println(fact);    
    }
    
}