import java.util.Scanner;
public class IncomeTaxCalculator{
    public static void main (String[] args){
        Scanner sc= new Scanner(System.in);
        int income= sc.nextInt();
        if(income<=10000){
            int tax=(int)(income*0.05);
            System.out.println(tax);
        }
        else if(income>10000 && income<=50000){
            int tax=(int)(income*0.10);
            System.out.println(tax);
        }
        else {
            int tax = (int)(income*0.20);
            System.out.println(tax);
        }
            
    }
}