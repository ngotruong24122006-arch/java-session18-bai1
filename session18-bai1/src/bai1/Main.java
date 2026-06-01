package bai1;

import java.sql.Date;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ProductManager manager =
                new ProductManager();

        int choice;

        do {

            System.out.println("\n********************PRODUCT MANAGEMENT****************");
            System.out.println("1. Danh sách sản phẩm");
            System.out.println("2. Thêm mới sản phẩm");
            System.out.println("3. Cập nhật sản phẩm");
            System.out.println("4. Xóa sản phẩm");
            System.out.println("5. Tìm kiếm theo tên");
            System.out.println("6. Sắp xếp theo giá");
            System.out.println("7. Thống kê danh mục");
            System.out.println("0. Thoát");

            try {

                choice =
                        Integer.parseInt(
                                sc.nextLine());

                switch (choice) {

                    case 1:
                        manager.listProducts();
                        break;

                    case 2:

                        System.out.print("Tên: ");
                        String name =
                                sc.nextLine();

                        System.out.print("Giá: ");
                        double price =
                                Double.parseDouble(
                                        sc.nextLine());

                        System.out.print("Tiêu đề: ");
                        String title =
                                sc.nextLine();

                        System.out.print("Danh mục: ");
                        String catalog =
                                sc.nextLine();

                        Product p =
                                new Product(
                                        name,
                                        price,
                                        title,
                                        new Date(System.currentTimeMillis()),
                                        catalog,
                                        true);

                        manager.addProduct(p);
                        break;

                    case 4:

                        System.out.print("ID: ");
                        int id =
                                Integer.parseInt(
                                        sc.nextLine());

                        manager.deleteProduct(id);
                        break;

                    case 5:

                        System.out.print("Tên cần tìm: ");
                        manager.searchProduct(
                                sc.nextLine());
                        break;

                    case 7:
                        manager.statisticCatalog();
                        break;

                    case 0:
                        System.exit(0);
                }

            } catch (Exception e) {

                System.out.println(
                        "Dữ liệu không hợp lệ!");
            }

        } while (true);
    }
}
