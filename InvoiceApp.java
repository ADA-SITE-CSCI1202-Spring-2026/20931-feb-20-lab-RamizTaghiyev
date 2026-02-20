import java.util.Scanner;

public class InvoiceApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("num of invoice");
        int n = sc.nextInt();
        sc.nextLine();

        Invoice[] invoices = new Invoice[n];

        for (int i = 0; i < n; i++) {

            System.out.println("inv " + (i + 1));

            System.out.print("num: ");
            String partNumber = sc.nextLine();

            System.out.print("desc: ");
            String description = sc.nextLine();

            System.out.print("amount: ");
            int quantity = sc.nextInt();

            System.out.print("price per item: ");
            double price = sc.nextDouble();
            sc.nextLine();

            invoices[i] = new Invoice(partNumber, description, quantity, price);
        }

        System.out.println("\n amounts:");

        for (int i = 0; i < n; i++) {
            System.out.println("inv " + (i + 1) +
                    ": " + invoices[i].getInvoiceAmount());
        }

        sc.close();
    }
}