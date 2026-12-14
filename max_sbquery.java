import java.util.Scanner;

public class max_sbquery {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        System.out.println("enter elements :");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int maxsum=arr[0];
        int currentsum=arr[0];
        for(int i=1;i<n;i++){
            currentsum=Math.max(arr[i], currentsum+arr[i]);
            if(currentsum>maxsum){
                maxsum=currentsum;
            }
        }
        System.out.println("max subquery sum :"+maxsum);
    }
    
}
