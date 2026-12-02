package dic2;

public class Data {
	public int giorno;
	
	public void mostraGiorno() {
		switch (giorno) {
			case 1: // 1 rappresenta Lunedì
				System.out.println("Oggi è Lunedì");
				break;//esco dallo switch
			case 2: // 2 rappresenta Martedì
				System.out.println("Oggi è Martedì");
				break;//esco dallo switch
			case 3: // ...Mercoledì
				System.out.println("Oggi è Mercoledì");
				break;//esco dallo switch
			case 4:// ...Giovedì
				System.out.println("Oggi è Giovedì");
				break;//esco dallo switch
			case 5://...Venerdì
				System.out.println("Oggi è Venerdì");
				break;//esco dallo switch
			case 6://...Sabato
				System.out.println("Oggi è Sabato");
				break;//esco dallo switch
			case 7://...Domenica
				System.out.println("Oggi è Domenica");
				break;//esco dallo switch
			default: // numero immesso non valido
				System.out.println("Giorno immesso non valido!");
				
		}
		
	}	
	
}
