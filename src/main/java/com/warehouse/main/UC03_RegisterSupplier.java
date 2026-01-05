package com.warehouse.main;
import java.util.Scanner;
import com.warehouse.dao.SupplierDao;
import com.warehouse.entity.Supplier;

public class UC03_RegisterSupplier {

    public void execute() {
        Scanner sc = new Scanner(System.in);
        Supplier s = new Supplier();

        System.out.print("Supplier ID: ");
        s.setSupplierId(sc.nextInt());
        sc.nextLine();

        System.out.print("Name: ");
        s.setName(sc.nextLine());

        System.out.print("GST Number: ");
        s.setGstNumber(sc.nextLine());

        System.out.print("Phone: ");
        s.setPhone(sc.nextLine());

        System.out.print("City: ");
        s.setCity(sc.nextLine());

        s.setStatus("ACTIVE");

        new SupplierDao().save(s);
        System.out.println("Supplier registered");
    }
}
