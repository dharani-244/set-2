import java.util.Scanner;

public class merge {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter array1 size :");
        int n1=sc.nextInt();
        System.out.println("enter array elements :");
        int[] arr1=new int[n1];
        for(int i=0;i<n1;i++){
            arr1[i]=sc.nextInt();
        }
        System.out.println("enter array2 size :");
        int n2=sc.nextInt();
        System.out.println("enter array elements :");
        int[] arr2=new int[n2];
        for(int i=0;i<n1;i++){
            arr2[i]=sc.nextInt();
        }
        int[] result = new int[n1 + n2];
        int i=0,j=0,k=0;
        while(i<n1 && j<n2){
            if(arr1[i]<=arr2[j]){
                result[k]=arr1[i];
                i++;
            }else{
                result[k]=arr2[j];
                j++;
            }
            k++;
        }
        while(i<n1){
            result[k]=arr1[i];
            i++;
            k++;
        }
        while(j<n2){
            result[k]=arr2[j];
            j++;
            k++;
        }
        System.out.println("result elements :");
        for(int num:result){
            System.out.println(num);
        }
    }
    
}
