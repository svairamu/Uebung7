package h3;

public class H3_main {
	public static void main(String[] args) {
		Mensch mensch = new Mensch();
		mensch.setName("Lisa");
		mensch.setGebJahr(2006);
		mensch.setAlter();
System.out.println("Alter (laut eigenen Aussagen) " + mensch.getAlter());
	}

}
