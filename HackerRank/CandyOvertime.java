import java.util.Scanner;
public class CandyOvertime{
public static void main (String[] args){
    Scanner sc =  new Scanner(System.in);
    int m = sc.nextInt();
    int n = sc.nextInt();
    if(n<=m){
        int earnings = n;
        System.out.println(earnings);
        
    }
    else{
        int earnings = (n-m);
        int remainearnings = earnings*2;
       int total = m+remainearnings;
        System.out.println(total);
    }
}
}