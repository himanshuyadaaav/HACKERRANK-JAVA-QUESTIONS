import java.util.Scanner;
public class TheGrades{
    public static void main (String[] args){
    Scanner sc = new Scanner(System.in);
    int a = sc.nextInt();
    int b = sc.nextInt();
    int c = sc.nextInt();
    if (a >=35 && b >=35 && c>=35 && a+b+c/3>=50){
        System.out.println("PASS");
        
    }
    else{
        System.out.println("FAIL");
    }
}
}