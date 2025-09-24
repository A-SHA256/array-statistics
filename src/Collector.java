import java.util.Scanner;

public class Collector {
    private final Scanner scanner = new Scanner(System.in);
    private int howMany;
    public int[] array;

    public void numOfItems() {
        while (true)
        {
            System.out.print("How may items you want to store? ");
            if (!scanner.hasNextInt()) {
                System.out.println("Invalid input");
                scanner.next();
                continue;
            }
            howMany = scanner.nextInt();
            break;
        }
    }

    public void storeItems() {
        array = new int[howMany];
        int i;
        for (i = 0; i < howMany; i++) {
            while (true)
            {
                System.out.printf("Item %d: ", i+1);
                if (!scanner.hasNextInt()) {
                    System.out.println("Invalid input");
                    scanner.next();
                    continue;
                }
                array[i] = scanner.nextInt();
                break;
            }
        }
    }
}
