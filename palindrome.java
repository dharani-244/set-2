import java.util.Scanner;

public class palindrome {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int temp=n;
        int product=0;
        while (n>0) {
            int rem=n%10;
            product=product*10+rem;
            n/=10;
        }
        if(product==n){
            System.out.println("palindrome");
        }else{
            System.out.println("not palindrome");
        }
    }
    
}
