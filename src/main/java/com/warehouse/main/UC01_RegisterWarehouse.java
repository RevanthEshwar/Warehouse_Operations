package com.warehouse.main;

import java.util.Scanner;
import com.warehouse.dao.WarehouseDao;
import com.warehouse.entity.Warehouse;

public class UC01_RegisterWarehouse {

    public void execute() {
        Scanner sc = new Scanner(System.in);
        WarehouseDao dao = new WarehouseDao();

        System.out.print("Warehouse ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        if (dao.getById(id) != null) {
            System.out.println("Warehouse already exists");
            return;
        }

        Warehouse w = new Warehouse();
        w.setWarehouseId(id);

        System.out.print("Name: ");
        w.setName(sc.nextLine());

        System.out.print("City: ");
        w.setCity(sc.nextLine());

        System.out.print("Status (ACTIVE/INACTIVE): ");
        w.setStatus(sc.nextLine());

        dao.save(w);
        System.out.println("Warehouse registered");
    }
}
