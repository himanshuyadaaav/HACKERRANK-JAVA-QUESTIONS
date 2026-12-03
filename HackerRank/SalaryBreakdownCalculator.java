import java.util.Scanner;
public class SalaryBreakdownCalculator{
    public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
        int CTC = sc.nextInt();
        int HRA = (CTC*20)/100;
        int PF = (CTC*10)/100;
        int Insurance = (CTC*5)/100;
        int OtherCharges = (CTC*5)/100;
        int TakehomeSalary = CTC -(HRA+PF+Insurance+OtherCharges);
        System.out.println("CTC: " +CTC);
        System.out.println("HRA: " +HRA);
        System.out.println("PF: " +PF);
        System.out.println("Insurance: " +Insurance);
        System.out.println("Other Charges: " +OtherCharges);
        System.out.println("Take-home Salary: " +TakehomeSalary);
        
}
}