import java.util.Scanner;

public class min_subarr_k {
        public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        int min=Integer.MAX_VALUE;
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("enter k value :");
        int k=sc.nextInt();
        for(int i=0;i<=arr.length-k;i++){
            int sum=0;
            for(int j=i;j<i+k;j++){
                sum+=arr[j];
            }
            min=Math.min(min,sum);
        }
         System.out.println(min);

    }
    
}
