package com.warehouse.main;
import java.util.Scanner;
import com.warehouse.dao.ProductDao;
import com.warehouse.entity.Product;

public class UC02_RegisterProduct {

    public void execute() {
        Scanner sc = new Scanner(System.in);
        ProductDao dao = new ProductDao();
        Product p = new Product();

        System.out.print("Product ID: ");
        p.setProductId(sc.nextInt());
        sc.nextLine();

        System.out.print("SKU: ");
        p.setSku(sc.nextLine());

        System.out.print("Name: ");
        p.setName(sc.nextLine());

        System.out.print("Category: ");
        p.setCategory(sc.nextLine());

        System.out.print("Unit Price: ");
        p.setUnitPrice(sc.nextDouble());

        System.out.print("Reorder Level: ");
        p.setReorderLevel(sc.nextInt());
        sc.nextLine();

        p.setStatus("ACTIVE");

        dao.save(p);
        System.out.println("Product registered");
    }
}
