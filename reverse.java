import java.util.Scanner;

public class reverse {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int product=0;
        while (n>0) {
            int rem=n%10;
            product=product*10+rem;
            n/=10;
        }
        System.out.println(product);
    }
    
}
