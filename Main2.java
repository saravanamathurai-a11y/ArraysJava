
import java.util.Scanner;

public class Main2 {
    public static void main (String[] args) {
        Scanner sc = new Scanner(System.in);
        for (int i = 10; i >= 1; i--){
            System.out.println(i);
        }
        int j = 0;
        while (j < 11) {
            System.out.println(j);
            j++;
        }
        int n = 5;
        int marks[] = new int[n];
        for (int x = 0; x < 5; x++) {
            marks[x] = sc.nextInt();
        }
        System.out.println("Here is your elements");
        for (int y = 0; y < 5; y++) {
            System.out.println(marks[y]);
        }
    }
}
