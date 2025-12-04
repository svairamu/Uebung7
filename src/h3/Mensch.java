package h3;

public class Mensch {
	public String name;
	public int gebJahr;
	public int alter;
	
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getGebJahr() {
		return gebJahr;
	}
	public void setGebJahr(int gebJahr) {
		if (1000 <= gebJahr && gebJahr < 10000) {
			this.gebJahr = gebJahr;
		}
	}
	public int getAlter() {
		return alter;
	}
	public void setAlter() {
		this.alter = 2025-gebJahr;
	}
	
}
