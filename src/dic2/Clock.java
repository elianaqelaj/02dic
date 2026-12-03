package dic2;

public class Clock {
	public double currentTime;
	
	
	
	public void displayPartOfDay() { // metodo di stampa per indicare i vari periodi del giorno
	
		
		//trasformo l'orario intero in un numero intero (esempio: 11.59 *100 = 1159)
		int orarioIntero = (int) currentTime;
		// Uso la divisione per separare le ore e i minuti
		int ore = orarioIntero / 100;   
		int minuti = orarioIntero - (ore*100); 
	
		// metto le condizioni in cui l'orario inserito non può essere valido
		if (currentTime <0.0 || currentTime > 24.0 || minuti > 0.59) {
			System.out.println("Errore: orario immesso non valido!");
		}
		
		else if (currentTime >= 6.0 && currentTime <=11.59) { // l'orario che parte dalle 6:00 in punto del mattino  e finisce alle 11:59
			System.out.println("È mattina"); // comprende il mattino
		} else if (currentTime >= 12.0 && currentTime <=17.59) { 
			System.out.println("È pomeriggio");
		} else if (currentTime >= 18.0 && currentTime <=22.59) { 
			System.out.println("È sera");
		}else {
			System.out.println("È notte");
		}
	}
}
//(currentTime >= 23.0 && currentTime <=05.59){ // Le ore restanti