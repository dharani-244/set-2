import java.util.Scanner;

public class product_array {
    
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int maxpro=Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++){
            int product=1; 
            for(int k=i;k<arr.length;k++){
                product*=arr[k];
                maxpro=Math.max(maxpro,product);
            } 
        }
        System.out.println(maxpro);
        
    }
}
