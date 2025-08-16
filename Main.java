import java.util.*;

public class Main {
    public static void main (String[] args) {
        Scanner sc = new Scanner(System.in);
            System.out.println("Enter your name: ");
            String name = sc.nextLine();
            System.out.println("Enter your lucky number: ");
            int num = sc.nextInt();

            if(num % 2 == 0) {
                System.out.println("Hello " + name + " Your favourite number is even");
            } else {
                System.out.println("Hello " + name + " Your favourite number is odd");
            }
}
}
