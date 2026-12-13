import java.util.Scanner;

public class missing {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int size=sc.nextInt();
        int n=size+1;
        int sum=0;
        System.out.println("enter array elements ;");
        int[] arr=new int[n];
        for(int i=0;i<size;i++){
            arr[i]=sc.nextInt();
            sum+=arr[i];
        }
        int actualsum=n*(n+1)/2;
        System.out.println("missing element :"+(actualsum-sum));
        
    }
    
}
