package uz.pdp.db;

import uz.pdp.entity.Basket;
import uz.pdp.entity.Customer;
import uz.pdp.entity.Product;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public interface Database {
    List<Customer> customers = Collections.synchronizedList(new ArrayList<>());
    List<Product> products = Collections.synchronizedList(new ArrayList<>());
    List<Basket> baskets = Collections.synchronizedList(new ArrayList<>());
}
