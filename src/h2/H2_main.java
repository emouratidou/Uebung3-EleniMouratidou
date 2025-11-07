package h2;

public class H2_main {
	public static void main(String[] args) {

	int jahr = 2007;
	boolean schalt = false;
	
	boolean A1 = (jahr % 4 == 0);
	boolean A2 = (jahr % 100 == 0);
	boolean A3 = (jahr % 400 == 0);
	
	if (A1 && A2 && A3) { 
		schalt = true ; }
	else { schalt = false ;}
	
	System.out.println("Jahr:" +jahr);
	System.out.println("Schalt:" + schalt);

	
	
	}
	
}
