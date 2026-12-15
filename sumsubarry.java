public class sumsubarry {
    public static void main(String[] args) {
        int[] arr={1,2,3};
    
        for(int i=0;i<arr.length;i++){
            int sum=0;
            
                for(int k=i;k<arr.length;k++){
                    sum+=arr[k];
                    System.out.println("index at "+k+" = "+sum); 
                }
                
            
           
        }
        
    }
    
}
