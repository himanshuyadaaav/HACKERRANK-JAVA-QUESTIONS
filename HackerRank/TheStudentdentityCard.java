import java.util.Scanner;

public class TheStudentdentityCard {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int erp = sc.nextInt();
        int age = sc.nextInt();
        sc.nextLine();
        String name = sc.nextLine();
        String address = sc.nextLine();
        
        System.out.println("ERP: " + erp);
        System.out.println("Age: " + age);
        System.out.println("Name: " + name);
        System.out.println("Address: " + address);
    }
}