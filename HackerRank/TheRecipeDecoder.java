import java.util.Scanner;
public class TheRecipeDecoder{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        String n = sc.next();
        int CountA = 0;
        int CountB = 0;
        for(int i=0;i<n.length();i++){
            char ch = n.charAt(i);
            if(ch =='A'){
               CountA++;
               }
               else if(ch == 'B'){
                   CountB++;
               }
            
        }
               if(CountA == CountB){
                   System.out.println("YES");
                   
               }
               else{
                   System.out.println("NO");
               }
        
        
    }
}