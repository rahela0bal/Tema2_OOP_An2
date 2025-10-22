package ro.emanuel.shoeshop.pojo;

public class ShoeShop {

    private int id;
    private String firma;
    private String modelul;
    private int pret;

    public ShoeShop(int id, String firma, String modelul, int pret) {
        this.id = id;
        this.firma = firma;
        this.modelul = modelul;
        this.pret = pret;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getFirma() {
        return firma;
    }

    public void setFirma(String firma) {
        this.firma = firma;
    }

    public String getModelul() {
        return modelul;
    }

    public void setModelul(String modelul) {
        this.modelul = modelul;
    }

    public int getPret() {
        return pret;
    }

    public void setPret(int pret) {
        this.pret = pret;
    }
}
