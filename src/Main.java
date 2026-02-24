import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        double C = 0.0;
        boolean done = false;
        String trash;

        do {
            System.out.print("Enter temp in Celsius: ");
            if (in.hasNextDouble()) {
                C = in.nextDouble();
                in.nextLine();
                done = true;
            } else {
                trash = in.nextLine();
                System.out.println("You Put " + trash);
                System.out.println("enter a valid number.");
            }
        } while (!done);

        double fahrenheit = C * 9.0 / 5.0 + 32.0;
        System.out.printf("Celsius: %.2f -> Fahrenheit: %.2f%n", C, fahrenheit);

        in.close();
    }
}