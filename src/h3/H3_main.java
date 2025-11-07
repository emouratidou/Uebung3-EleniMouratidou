package h3;

public class H3_main {
	public static void main(String[] args) {
	
		int max = 5;
		int fix = 2;
		int wartend = 12;
		boolean istVoll = false;
		int freiePlaetze = max- fix ;
			
	int anzahl = Math.min(freiePlaetze , wartend);
	fix = anzahl + fix;
	wartend = wartend - anzahl; 
	
	if (max == fix) {
		istVoll = true;
	}else { istVoll = false; }
	
	System.out.println("Max: " +max);
	System.out.println("Fix: " +fix);
	System.out.println("Wartend: " +wartend);
	System.out.println("IstVoll: " +istVoll);
	
	
	}
}
