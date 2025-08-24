import java.util.Scanner;

public class Main {
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Name input :");
        String name = scanner.nextLine();

        System.out.println("Age input:");
        int age = scanner.nextInt();

        System.out.println("Height input");
        double height = scanner.nextDouble();

        System.out.println("Name: " + name + " Age: " + age +" height: " + height);
        scanner.close();
    }
}