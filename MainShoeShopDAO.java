package ro.emanuel.shoeshop;

import java.sql.SQLException;
import java.util.ArrayList;
import ro.emanuel.shoeshop.dao.ShoeShopDAO;
import ro.emanuel.shoeshop.pojo.ShoeShop;

public class MainShoeShopDAO {

    public static void main(String[] args) throws SQLException {

        // Aducem toate produsele
        ArrayList<ShoeShop> shoes = ShoeShopDAO.getAll();
        for (ShoeShop s : shoes) {
            System.out.println(s.getId() + ":" + s.getFirma() + ":" + s.getModelul() + ":" + s.getPret());
        }

        // Insert
        // ShoeShop newShoe = new ShoeShop(5, "Nike", "Air Max", 1200);
        // ShoeShopDAO.createShoe(newShoe);

        // Delete
        boolean deleted = ShoeShopDAO.deleteShoe(5);
        System.out.println(deleted ? "Shoe has been deleted!" : "Shoe not found in DB!");

        // Update
        ShoeShop updateShoe = new ShoeShop(6, "Adidas", "UltraBoost", 1500);
        ShoeShopDAO.updateShoe(updateShoe);
    }
}

