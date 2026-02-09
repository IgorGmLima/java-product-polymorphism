package application;

import entities.ImportedProduct;
import entities.Product;
import entities.UsedProduct;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class Program {

    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        List<Product> list = new ArrayList<>();

        System.out.print("Enter the number of products: ");
        int n = sc.nextInt();
        sc.nextLine();

        for (int i = 1; i <= n; i++) {
            System.out.printf("Product #%d data:\n", i);

            System.out.print("Common, used or imported (c/u/i)? ");
            char productType = sc.nextLine().toLowerCase().charAt(0);

            System.out.print("Name: ");
            String productName = sc.nextLine();
            System.out.print("Price: ");
            double productPrice = sc.nextDouble();

            if (productType == 'c') {
                sc.nextLine();
                list.add(new Product(productName, productPrice));
            } else if (productType == 'u') {
                sc.nextLine();
                System.out.print("Manufacture date (DD/MM/YYYY): ");
                String manufactureDate = sc.nextLine();

                list.add(new UsedProduct(
                        productName, productPrice,
                        LocalDate.parse(manufactureDate, UsedProduct.DATE_FMT)));
            } else if (productType == 'i') {
                System.out.print("Customs fee: ");
                double customsFee = sc.nextDouble();
                
                sc.nextLine();
                list.add(new ImportedProduct(productName, productPrice, customsFee));
            }
        }

        System.out.println();
        System.out.println("PRICE TAGS:");
        
        for (Product product : list) {
            System.out.println(product.priceTag());
        }

        sc.close();
    }

}
