import java.util.HashMap;
import java.util.Scanner;

public class first_nonrepeat_string {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String n=sc.next();
        HashMap<Character,Integer> map=new HashMap<>();
        for(int i=0;i<n.length();i++){
            char c=n.charAt(i);
            if(map.containsKey(c)){
                map.put(c,map.get(c)+1);
            }else{
                map.put(c,1);
            }
            
        }
        for(int i=0;i<n.length();i++){
             char ch = n.charAt(i);

            if (map.get(ch) == 1) {
                System.out.println(ch);
                return;
            }        
        }
    }
    
}
