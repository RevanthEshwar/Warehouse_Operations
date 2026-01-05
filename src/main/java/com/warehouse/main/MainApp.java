package com.warehouse.main;

import java.time.LocalDate;
import java.util.Scanner;

public class MainApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n========== WareOps Lite ==========");
            System.out.println("1.  UC01 Register Warehouse");
            System.out.println("2.  UC02 Register Product");
            System.out.println("3.  UC03 Register Supplier");
            System.out.println("4.  UC04 Create Bin");
            System.out.println("5.  UC05 Create Purchase Receipt");
            System.out.println("6.  UC06 Create Sales Order");
            System.out.println("7.  UC07 Dispatch Shipment");
            System.out.println("8.  UC08 Confirm Delivery");
            System.out.println("9.  UC09 Process Return");
            System.out.println("10. UC10 Deactivate Product");

            System.out.println("----- REPORTS -----");
            System.out.println("11. RPT01 Monthly Sales Revenue");
            System.out.println("12. RPT02 Top Selling Products");
            System.out.println("13. RPT03 Low Stock Alert");
            System.out.println("14. RPT04 Supplier Spend");
            System.out.println("15. RPT05 Inbound vs Outbound");
            System.out.println("16. RPT06 Late Deliveries");
            System.out.println("17. RPT07 Return Rate By Product");
            System.out.println("18. RPT08 Customer Revenue Ranking");
            System.out.println("19. RPT09 Customer Revenue (Names)");
            System.out.println("20. RPT10 Paged Order Listing");
            System.out.println("21. RPT11 Close Old Returns");
            System.out.println("22. RPT12 Delete Cancelled Orders");

            System.out.println("0. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                // ===== USE CASES =====
                case 1 -> new UC01_RegisterWarehouse().execute();
                case 2 -> new UC02_RegisterProduct().execute();
                case 3 -> new UC03_RegisterSupplier().execute();
                case 4 -> new UC04_CreateBin().execute();
                case 5 -> new UC05_CreatePurchaseReceipt().execute();
                case 6 -> new UC06_CreateSalesOrder().execute();
                case 7 -> new UC07_DispatchShipment().execute();
                case 8 -> new UC08_ConfirmDelivery().execute();
                case 9 -> new UC09_ProcessReturn().execute();
                case 10 -> new UC10_DeactivateProduct().execute();

                // ===== REPORTS =====
                case 11 -> {
                    System.out.print("Month (1-12): ");
                    int m = sc.nextInt();
                    System.out.print("Year: ");
                    int y = sc.nextInt();
                    new RPT01_MonthlySalesRevenue().execute(m, y);
                }

                case 12 -> {
                    System.out.print("Month (1-12): ");
                    int m = sc.nextInt();
                    System.out.print("Year: ");
                    int y = sc.nextInt();
                    new RPT02_TopSellingProducts().execute(m, y);
                }

                case 13 -> {
                    System.out.print("Warehouse ID: ");
                    int wid = sc.nextInt();
                    new RPT03_LowStockAlert().execute(wid);
                }

                case 14 -> {
                    System.out.print("Month (1-12): ");
                    int m = sc.nextInt();
                    System.out.print("Year: ");
                    int y = sc.nextInt();
                    new RPT04_SupplierSpendMonthly().execute(m, y);
                }

                case 15 -> {
                    System.out.print("Warehouse ID: ");
                    int wid = sc.nextInt();
                    System.out.print("From date (YYYY-MM-DD): ");
                    LocalDate from = LocalDate.parse(sc.next());
                    System.out.print("To date (YYYY-MM-DD): ");
                    LocalDate to = LocalDate.parse(sc.next());
                    new RPT05_InboundVsOutbound().execute(wid, from, to);
                }

                case 16 -> {
                    System.out.print("Warehouse ID: ");
                    int wid = sc.nextInt();
                    System.out.print("From date (YYYY-MM-DD): ");
                    LocalDate from = LocalDate.parse(sc.next());
                    System.out.print("To date (YYYY-MM-DD): ");
                    LocalDate to = LocalDate.parse(sc.next());
                    new RPT06_LateDeliveries().execute(wid, from, to);
                }

                case 17 -> {
                    System.out.print("Warehouse ID: ");
                    int wid = sc.nextInt();
                    System.out.print("From date (YYYY-MM-DD): ");
                    LocalDate from = LocalDate.parse(sc.next());
                    System.out.print("To date (YYYY-MM-DD): ");
                    LocalDate to = LocalDate.parse(sc.next());
                    new RPT07_ReturnRateByProduct().execute(wid, from, to);
                }

                case 18 -> {
                    System.out.print("Month (1-12): ");
                    int m = sc.nextInt();
                    System.out.print("Year: ");
                    int y = sc.nextInt();
                    new RPT08_CustomerRevenueRanking().execute(m, y);
                }

                case 19 -> {
                    System.out.print("Month (1-12): ");
                    int m = sc.nextInt();
                    System.out.print("Year: ");
                    int y = sc.nextInt();
                    new RPT09_ReadableRevenueReport().execute(m, y);
                }

                case 20 -> {
                    System.out.print("Warehouse ID: ");
                    int wid = sc.nextInt();
                    System.out.print("Page No: ");
                    int page = sc.nextInt();
                    System.out.print("Page Size: ");
                    int size = sc.nextInt();
                    new RPT10_PagedOrderListing().execute(wid, page, size);
                }

                case 21 -> {
                    System.out.print("Cutoff date (YYYY-MM-DD): ");
                    LocalDate cutoff = LocalDate.parse(sc.next());
                    new RPT11_BulkCloseOldReturns().execute(cutoff);
                }

                case 22 -> {
                    System.out.print("Cutoff date (YYYY-MM-DD): ");
                    LocalDate cutoff = LocalDate.parse(sc.next());
                    new RPT12_BulkDeleteCancelledOrders().execute(cutoff);
                }

                case 0 -> {
                    System.out.println("Exiting WareOps Lite...");
                    System.exit(0);
                }

                default -> System.out.println("Invalid choice!");
            }
        }
    }
}
