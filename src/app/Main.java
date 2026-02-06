package app;

import service.ProductService;
import service.OrderService;

public class Main {
    public static void main(String[] args) {

        ProductService productService = new ProductService();
        OrderService orderService = new OrderService();

        productService.viewProducts();

        // placing a dummy order
        orderService.placeOrder(1, 55500.0);
    }
}




