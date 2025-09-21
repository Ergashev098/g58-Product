package uz.pdp.service;


import uz.pdp.entity.Product;

import static uz.pdp.db.Database.products;
import static uz.pdp.utils.AppUtils.scanner;
import static uz.pdp.utils.AppUtils.scannerStr;

public class ProductService {
    public static void runProductService() {
        w:
        while (true) {
            System.out.println("""
                    1. Product Yaratish
                    2. Product O`chirish
                    3. Product lar quantity sini oshirish :
                    4. Return to Main Menu
                    """);
            switch (scanner.nextInt()) {
                case 1 -> {
                    newProduct();
                }
                case 2 -> {
                    newProduct();
                }
                case 4 -> {
                    break w;
                }
                default -> {
                    System.out.println("Noto`g`ri tanlov");
                }
            }
        }
    }

    private static void newProduct() {
        System.out.print("Enter product name: ");
        String name = scannerStr.nextLine();
        System.out.print("Enter product price: ");
        double price = scanner.nextDouble();
        System.out.print("Enter product quantity: ");
        int quantity = scanner.nextInt();

        if (products.isEmpty()) {
            products.add(new Product(
                    1,
                    name,
                    price,
                    quantity
            ));
        } else {
            products.add(new Product(
                    products.get(products.size()-1).getId()+1,
                    name,
                    price,
                    quantity
            ));
        }
        System.out.println("🎉🎉 %s muvaffaqiyatli yaratildi. 🎉🎉".formatted(name));

    }
}
