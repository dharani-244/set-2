import java.util.Scanner;

public class moves_zero {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int size=sc.nextInt();
        System.out.println("array elements :");
        int[] arr=new int[size];
        for(int i=0;i<size;i++){
            arr[i]=sc.nextInt();
        }
        int[] res=new int[size];
        int index=0;
        for(int i=0;i<size;i++){
            if(arr[i]!=0){
                res[index++]=arr[i];
            }
        }
        System.out.println("after moving zeroes :");
        for(int num :res){
            System.out.println(num);
        }
    }
    
}
