package bai1;

import java.sql.*;

public class ProductManager {

    private final String URL =
            "jdbc:postgresql://localhost:5432/ProductManagement";
    private final String USER = "postgres";
    private final String PASSWORD = "123456";

    public void addProduct(Product p) {

        try (Connection conn =
                     DriverManager.getConnection(
                             URL, USER, PASSWORD)) {

            conn.setAutoCommit(false);

            CallableStatement cs =
                    conn.prepareCall(
                            "CALL add_product(?,?,?,?,?)");

            cs.setString(1, p.getName());
            cs.setDouble(2, p.getPrice());
            cs.setString(3, p.getTitle());
            cs.setDate(4, p.getCreated());
            cs.setString(5, p.getCatalog());

            cs.execute();

            conn.commit();

            System.out.println("Thêm thành công");

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public void listProducts() {

        try (Connection conn =
                     DriverManager.getConnection(
                             URL, USER, PASSWORD);

             PreparedStatement ps =
                     conn.prepareStatement(
                             "SELECT * FROM get_all_products()")) {

            ResultSet rs =
                    ps.executeQuery();

            while (rs.next()) {

                System.out.println(
                        rs.getInt("product_id")
                                + " - "
                                + rs.getString("product_name")
                                + " - "
                                + rs.getDouble("product_price"));
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public void deleteProduct(int id) {

        try (Connection conn =
                     DriverManager.getConnection(
                             URL, USER, PASSWORD);

             CallableStatement cs =
                     conn.prepareCall(
                             "CALL delete_product(?)")) {

            cs.setInt(1, id);
            cs.execute();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public void searchProduct(String name) {

        try (Connection conn =
                     DriverManager.getConnection(
                             URL, USER, PASSWORD);

             PreparedStatement ps =
                     conn.prepareStatement(
                             "SELECT * FROM search_product(?)")) {

            ps.setString(1, name);

            ResultSet rs =
                    ps.executeQuery();

            while (rs.next()) {

                System.out.println(
                        rs.getString("product_name"));
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public void statisticCatalog() {

        try (Connection conn =
                     DriverManager.getConnection(
                             URL, USER, PASSWORD);

             PreparedStatement ps =
                     conn.prepareStatement(
                             "SELECT * FROM statistic_catalog()")) {

            ResultSet rs =
                    ps.executeQuery();

            while (rs.next()) {

                System.out.println(
                        rs.getString("catalog")
                                + " : "
                                + rs.getInt("total"));
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
