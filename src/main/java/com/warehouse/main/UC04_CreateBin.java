package com.warehouse.main;
import java.util.Scanner;
import com.warehouse.dao.BinDao;
import com.warehouse.entity.Bin;

public class UC04_CreateBin {

    public void execute() {
        Scanner sc = new Scanner(System.in);
        Bin b = new Bin();

        System.out.print("Bin ID: ");
        b.setBinId(sc.nextInt());

        System.out.print("Warehouse ID: ");
        b.setWarehouseId(sc.nextInt());
        sc.nextLine();

        System.out.print("Code: ");
        b.setCode(sc.nextLine());

        System.out.print("Zone: ");
        b.setZone(sc.nextLine());

        System.out.print("Capacity: ");
        b.setCapacity(sc.nextInt());
        sc.nextLine();

        b.setStatus("ACTIVE");

        new BinDao().save(b);
        System.out.println("Bin created");
    }
}
