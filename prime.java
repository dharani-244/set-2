import java.util.Scanner;

public class prime {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter start number :");
        int start=sc.nextInt();
        System.out.println("enter end number :");
        int end=sc.nextInt();
        int count=0;
        for(int i=start;i<=end;i++){
            boolean prime=true;
           for(int j=2;j*j<=i;j++){
            if(i%j==0){
                prime=false;
                break;
                
            }
           }
           if(prime){
            System.out.print(i+" ");
           }
        }
         
    }
    
}
