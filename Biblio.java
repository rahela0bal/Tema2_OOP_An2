package ro.emanuel.biblio.pojo;

public class Biblio {

	private int id;
	private String autorul;
	private String titlul;
	private int anul;
	

	public Biblio(int id, String autorul, String titlul, int anul) {
		super();
		this.id = id;
		this.autorul = autorul;
		this.titlul = titlul;
		this.anul = anul;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getAutorul() {
		return autorul;
	}
	public void setAutorul(String autorul) {
		this.autorul = autorul;
	}
	public String getTitlul() {
		return titlul;
	}
	public void setTitlul(String titlul) {
		this.titlul = titlul;
	}
	public int getAnul() {
		return anul;
	}
	public void setAnul(int anul) {
		this.anul = anul;
	}
	
}
