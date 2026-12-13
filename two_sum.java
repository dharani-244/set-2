import java.util.Scanner;

public class two_sum {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter size :");
        int n=sc.nextInt();
        int[] arr=new int[n];
        System.out.println("enter array elements :");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("enter target :");
        int target=sc.nextInt();
        int[] res=new int[2];
        for(int i=0;i<n;i++){
            if(i+1<n&&arr[i]+arr[i+1]==target){
                res[0]=i;
                res[1]=i+1;
            }
        }
        for(int num:res){
            System.out.print(num+" ");
        }
    }
    
}
