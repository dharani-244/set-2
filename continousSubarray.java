public class continousSubarray {
    
    public static void main(String[] args) {
        int[] arr={-2,1,-3,4,-1,2,1,-5,4};
        int max=0;
        int sum=0;
        int temstart=0;
        int start=0; int end=0;
        for(int i=0;i<arr.length;i++){
            sum+=arr[i];
            if(sum>max){
                max=sum;
                start=temstart;
                end=i;
            }
            if(sum<0){
                sum=0;
                temstart=i+1;
            }
              
        }
        System.out.println(max);
        for(int i=start;i<=end;i++){
            System.out.print(arr[i]+" ");
        }
       
        
    }
    
}
