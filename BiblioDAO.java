package ro.emanuel.biblio.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

import ro.emanuel.biblio.pojo.Biblio;
import ro.emanuel.biblio.helpers.DBHelper;

public class BiblioDAO {
    
    // READ - aduce toate înregistrările din tabela biblio
    public static ArrayList<Biblio> getAll() throws SQLException {
        Connection conn = DBHelper.getConnection();
        Statement stmt = conn.createStatement();
        
        String query = "SELECT * FROM biblio";
        ResultSet rs = stmt.executeQuery(query);
        
        ArrayList<Biblio> result = new ArrayList<>();
        
        while (rs.next()) {
            int id = rs.getInt("id");
            String autorul = rs.getString("autorul");
            String titlul = rs.getString("titlul");
            int anul = rs.getInt("anul");
            
            Biblio b = new Biblio(id, autorul, titlul, anul);
            result.add(b);
        }
        
        DBHelper.closeConnection();
        return result;
    }
    
    // CREATE - adaugă o carte în tabelă
    public static void createBiblio(Biblio biblio) throws SQLException {
        Connection conn = DBHelper.getConnection();
        
        String query = "INSERT INTO biblio (id, autorul, titlul, anul) VALUES (?, ?, ?, ?)";
        PreparedStatement stmt = conn.prepareStatement(query);
        
        stmt.setInt(1, biblio.getId());
        stmt.setString(2, biblio.getAutorul());
        stmt.setString(3, biblio.getTitlul());
        stmt.setInt(4, biblio.getAnul());
        
        stmt.executeUpdate();
        DBHelper.closeConnection();
    }
    
    // DELETE - șterge o carte după id
    public static boolean deleteBiblio(int id) throws SQLException {
        Connection conn = DBHelper.getConnection();
        String query = "DELETE FROM biblio WHERE id = " + id;
        Statement stmt = conn.createStatement();
        int affectedRows = stmt.executeUpdate(query);
        DBHelper.closeConnection();
        return affectedRows > 0;
    }
    
    // UPDATE - modifică o carte existentă
    public static void updateBiblio(Biblio biblio) throws SQLException {
        Connection conn = DBHelper.getConnection();
        
        String query = "UPDATE biblio SET autorul = ?, titlul = ?, anul = ? WHERE id = ?";
        PreparedStatement stmt = conn.prepareStatement(query);
        
        stmt.setString(1, biblio.getAutorul());
        stmt.setString(2, biblio.getTitlul());
        stmt.setInt(3, biblio.getAnul());
        stmt.setInt(4, biblio.getId());
        
        stmt.executeUpdate();
        DBHelper.closeConnection();
    }
}
