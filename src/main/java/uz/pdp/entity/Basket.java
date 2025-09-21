package uz.pdp.entity;

import java.util.Date;
import java.util.List;

public class Basket {
    private Integer id;
    private Customer customer;
    private List<Product> products;
    private Date time;

    public Basket() {
    }

    public Basket(Integer id, Customer customer, List<Product> products, Date time) {
        this.id = id;
        this.customer = customer;
        this.products = products;
        this.time = time;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public List<Product> getProducts() {
        return products;
    }

    public void setProducts(List<Product> products) {
        this.products = products;
    }

    public Date getTime() {
        return time;
    }

    public void setTime(Date time) {
        this.time = time;
    }

    @Override
    public String toString() {
        return "Basket{" +
                "id=" + id +
                ", customer=" + customer +
                ", products=" + products +
                ", time=" + time +
                '}';
    }
}
