package uz.pdp;

import uz.pdp.service.BasketService;
import uz.pdp.service.CustomerService;
import uz.pdp.service.ProductService;
import uz.pdp.utils.AppUtils;

import static uz.pdp.service.BasketService.runBasketService;
import static uz.pdp.service.CustomerService.runCustomerService;
import static uz.pdp.utils.AppUtils.scanner;
import static uz.pdp.service.ProductService.runProductService;

public class Main {
    public static void main(String[] args) {
        System.out.println("Online Do`konimizga xush kelibsiz🎉");
        w:while (true) {
            System.out.println("""
                    1. Product Service
                    2. Customer Service
                    3. Basket Service
                    4. Exit
                    """);
            switch (scanner.nextInt()) {
                case 1 -> {
                    runProductService();
                }
                case 2 -> {
                    runCustomerService();
                }
                case 3 -> {
                    runBasketService();
                }
                case 4 -> {
                    System.out.println("Tashrifingiz uchun rahmat👏👏👏");
                    break w;
                }
                default -> {
                    System.out.println("Noto`g`ri tanlov");
                }
            }

        }
    }
}
