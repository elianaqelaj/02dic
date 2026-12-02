package dic2;

public class Clock {
	public double currentTime;
	
	public void displayPartOfDay() { // metodo di stampa per indicare i vari periodi del giorno
	
		
		
		if (currentTime >= 6.0 && currentTime <=11.59) { // l'orario che parte dalle 6:00 in punto del mattino  e finisce alle 11:59
			System.out.println("Mattina"); // comprende il mattino
		} else if (currentTime >= 12.0 && currentTime <=17.59) { 
			System.out.println("Pomeriggio");
		} else if (currentTime >= 18.0 && currentTime <=22.59) { 
			System.out.println("Sera");
		}else if (currentTime >= 23.0 && currentTime <=05.59){ // Le ore restanti
			System.out.println("Notte");
		}else { // se gli orari immessi sono inesistenti
			System.out.println("Errore: orario immesso non valido!");
		}
	}
}
