import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;

public class Main {
    public static void main(String[] arg) throws FileNotFoundException {
        File file = new File("bottles.txt");
        Scanner scanner = new Scanner(file);
        double total = 0;
        double amount = 0;
        double l = 0;
        while(scanner.hasNextLine()) {
            l += 1;
            String line = scanner.nextLine();
            Scanner lineScanner = new Scanner(line);
            Bottle b = new Bottle(lineScanner.nextInt());
            while(lineScanner.hasNextInt()) {
                amount = b.updateAmount(lineScanner.nextInt());
            }
            total += amount;
            System.out.println("Line " + l + " has " + b.getAmount() + " ml out of " + b.getCapacity() + " ml");
            lineScanner.close();
        }
        System.out.println(total);
        scanner.close();
    }
}