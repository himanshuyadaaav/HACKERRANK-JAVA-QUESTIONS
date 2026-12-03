import java.util.Scanner;
public class theCrowdedRestaurant{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int m = sc.nextInt();
        int n = sc.nextInt();
        int current = 0;
        int count = 0;
        for(int i=0;i<m;i++){
            int Event=sc.nextInt();
            current = current+Event;
            if(current>n)
               {
                   count++;
               }        }
               System.out.println(count);
    }
}