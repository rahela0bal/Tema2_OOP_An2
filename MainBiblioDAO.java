package ro.emanuel.biblio;

import java.util.ArrayList;
import java.sql.SQLException;

import ro.emanuel.biblio.dao.BiblioDAO;
import ro.emanuel.biblio.pojo.Biblio;

public class MainBiblioDAO {

    public static void main(String[] args) throws SQLException {
        
        // aducem toate înregistrările din DB
        ArrayList<Biblio> biblios = BiblioDAO.getAll();

        // afișăm lista
        for (Biblio b : biblios) {
            System.out.println(b.getId() + ":" + b.getAutorul() + ":" + b.getTitlul() + ":" + b.getAnul());
        }

        			// insert
        //Biblio x = new Biblio(5, "Chris Evans", "Ethics in Business", 2006);
        //BiblioDAO.createBiblio(x);

        // delete
        boolean deleted = BiblioDAO.deleteBiblio(19);
        if (deleted) {
            System.out.println("Biblio has been deleted!");
        } else {
            System.out.println("Biblio was not found in DB!");
        }

        // update
        Biblio x = new Biblio(20, "Author Name", "Title Example", 2025);
        BiblioDAO.updateBiblio(x);
    }
}
