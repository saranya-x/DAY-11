import java.util.Scanner;
class Fitness{
    String name;
    int age;
    double amount;
    void input() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Name: ");
        name = sc.nextLine();
        System.out.print("Enter Age: ");
        age = sc.nextInt(); 
        System.out.print("Enter Amount: ");
        amount = sc.nextDouble();
    }
    void calculate() {
        double discount = 0;
        if (amount > 60) {
            discount = amount * 10 / 100;
            System.out.println("amount: HIGH");
        }else {
            System.out.println("amount: LOW");
        }
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Amount: " + amount);
        System.out.println("Discount: " + discount);
        System.out.println("Final Amount: " + (amount - discount));
    }
}
public class Fitnessmember {
    public static void main(String[] args) {
        Fitness f = new Fitness();
        f.input();
        f.calculate();
    }
}

         