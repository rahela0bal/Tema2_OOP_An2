package ro.emanuel.shoeshop.dao;

import java.sql.*;
import java.util.ArrayList;
import ro.emanuel.shoeshop.helpers.DBHelper;
import ro.emanuel.shoeshop.pojo.ShoeShop;

public class ShoeShopDAO {

    // READ - toate înregistrările
    public static ArrayList<ShoeShop> getAll() throws SQLException {
        Connection conn = DBHelper.getConnection();
        Statement stmt = conn.createStatement();
        String query = "SELECT * FROM shoeshop";
        ResultSet rs = stmt.executeQuery(query);

        ArrayList<ShoeShop> result = new ArrayList<>();
        while (rs.next()) {
            int id = rs.getInt("id");
            String firma = rs.getString("firma");
            String modelul = rs.getString("modelul");
            int pret = rs.getInt("pret");

            result.add(new ShoeShop(id, firma, modelul, pret));
        }

        DBHelper.closeConnection();
        return result;
    }

    // CREATE
    public static void createShoe(ShoeShop shoe) throws SQLException {
        Connection conn = DBHelper.getConnection();
        String query = "INSERT INTO shoeshop (id, firma, modelul, pret) VALUES (?, ?, ?, ?)";
        PreparedStatement stmt = conn.prepareStatement(query);

        stmt.setInt(1, shoe.getId());
        stmt.setString(2, shoe.getFirma());
        stmt.setString(3, shoe.getModelul());
        stmt.setInt(4, shoe.getPret());

        stmt.executeUpdate();
        DBHelper.closeConnection();
    }

    // DELETE
    public static boolean deleteShoe(int id) throws SQLException {
        Connection conn = DBHelper.getConnection();
        String query = "DELETE FROM shoeshop WHERE id = ?";
        PreparedStatement stmt = conn.prepareStatement(query);
        stmt.setInt(1, id);
        int affectedRows = stmt.executeUpdate();
        DBHelper.closeConnection();
        return affectedRows > 0;
    }

    // UPDATE
    public static void updateShoe(ShoeShop shoe) throws SQLException {
        Connection conn = DBHelper.getConnection();
        String query = "UPDATE shoeshop SET firma = ?, modelul = ?, pret = ? WHERE id = ?";
        PreparedStatement stmt = conn.prepareStatement(query);

        stmt.setString(1, shoe.getFirma());
        stmt.setString(2, shoe.getModelul());
        stmt.setInt(3, shoe.getPret());
        stmt.setInt(4, shoe.getId());

        stmt.executeUpdate();
        DBHelper.closeConnection();
    }
}
