package dic10;

import java.util.Scanner;

public class Cellulare {
	private double creditoDisponibile;
	private double tariffa;
	private int chiamateEffettuate;
	public double importo;
	public double centesimi;
	boolean acceso = true;
	Scanner IN = new Scanner(System.in);
	
	public Cellulare() {
		creditoDisponibile = 0;
		tariffa = 0;
		chiamateEffettuate = 0;
	}
	
	public void Ricarica() {
		System.out.println("Si effettuano ricariche da: 5, 10 o 25€");
        System.out.print("Digiti l'importo richiesto: ");
        double importo = IN.nextDouble();
		if (importo == 5) {
			System.out.print("conferma? (1) per continuare: ");
			String Conferma = IN.nextLine();
			
			if (Conferma.equals("1")) {
				creditoDisponibile = creditoDisponibile + 500;
				System.out.println("Hai effettuato una ricarica da 5€");
				
			} else {
				System.out.println("Ricarica annullata");
			}
			
		} else if (importo == 10) {
			System.out.print("conferma? (1) per continuare: ");
			String Conferma = IN.nextLine();
			
			if (Conferma.equals("1")) {
				creditoDisponibile = creditoDisponibile + 1000;
				System.out.println("Hai effettuato una ricarica da 10€");
				
			} else {
				System.out.println("Ricarica annullata");
			}
			
		} else if (importo == 25) {
			System.out.print("conferma? (1) per continuare): ");
			String Conferma = IN.nextLine();
			
			if (Conferma.equals("1")) {
				creditoDisponibile = creditoDisponibile + 2500;
				System.out.println("Hai effettuato una ricarica da 25€");
				
			} else {
				System.out.println("Ricarica annullata");
			}
			
		} else {
			System.out.println("Importo non disponibile");
		}
	}
	
	public void impostaTariffa() {
		System.out.print("Costo tariffa al minuto (in centesimi): ");
        double centesimi = IN.nextDouble();
		if (centesimi > 0) {
			tariffa = centesimi;
			System.out.println("Tariffa impostata");
		} else {
			System.out.println("Tariffa non valida");
		}
	
	}
	
	public void Chiamata() {
		if (creditoDisponibile > 0 && tariffa > 0) {
			System.out.print("Digita il numero da chiamare: ");
			String Tel = IN.nextLine();
			System.out.print("Imposta la durata della chiamata (in minuti): ");
			int durata = IN.nextInt();
			chiamateEffettuate = chiamateEffettuate + 1;
			if ((durata*tariffa)/100 <= creditoDisponibile) {
				creditoDisponibile = creditoDisponibile - durata*tariffa;
				System.out.println("chiamata a: " + Tel);
			} else {
				creditoDisponibile = 0;
				System.out.println("Chiamata interrotta: credito terminato");
			}
			
		} else if (creditoDisponibile <= 0) {
			System.out.println("Credito nullo");
		} else if (tariffa <= 0){
			System.out.println("Tariffa non impostata");
		}
	
	}
	
	public void visualizzaCredito() {
		System.out.println("Credito disponibile: " + creditoDisponibile/100 + "€");
	}
	
	public void visualizzaChiamate() {
		System.out.println("Chiamate effettuate: " + chiamateEffettuate);
	}
	
	public void azzeraChiamate() {
		System.out.print("Cancellare chiamate? (premi (1) per confermare): ");
		int canc = IN.nextInt();
		if (canc == 1) {
			chiamateEffettuate = 0;
			System.out.println("Chiamate cancellate");
		} else {
			System.out.println("Operazione annullata");
		}
		
	}
	
	public void spegnimento() {
		acceso = false;
	}
	
}

