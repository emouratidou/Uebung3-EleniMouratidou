package h1;

public class H1_main {
	public static void main(String[] args) {
		
	double guthaben = -100;
	double monEingang = 200;
	int rating = -2;
	boolean warnhinweis = false;
	boolean negativ = false;
	
	
	double betragGuthaben;
    if (guthaben < 0) {
        betragGuthaben = guthaben * -1;
    } else {
        betragGuthaben = guthaben;
    }
    double betragMonEingang;
    if (monEingang < 0) {
        betragMonEingang = monEingang * -1;
    } else {
        betragMonEingang = monEingang;
        
        
	
	if (guthaben < 0) {
		negativ = true ;
	}
	else { negativ = false ;}	
	
	if (guthaben > 0) {
		rating += 3;
	}
	
	if (guthaben == 0) {
		rating += 2;
	}
	
	
	
	if (guthaben < 0 && betragMonEingang >= betragGuthaben){
		rating += 1;
	}
	else { rating -= 1;}
	
	
	if (guthaben < 0 && betragMonEingang < betragGuthaben && (rating < 0)){
		warnhinweis = true ;
	}
		else { warnhinweis = false ; }
	
	
	System.out.println( "Guthaben: " +guthaben);
	System.out.println( "MonEingang: " +monEingang);
	System.out.println( "Rating: " +rating);
	System.out.println( "Warnhinweis: " +warnhinweis);
	System.out.println( "Negativ: " +negativ);
	
	}
	
}
}
