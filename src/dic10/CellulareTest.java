package dic10;

import java.util.Scanner;

public class CellulareTest {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Cellulare cellulare = new Cellulare();

        String effetto;
        boolean acceso = true;
        	
        System.out.println(" ");
        System.out.println("** MENU CELLULARE **");
        System.out.println("--------------------");
        System.out.println("1. Ricarica");
        System.out.println("2. Imposta tariffa");
        System.out.println("3. Chiama");
        System.out.println("4. Visualizza credito");
        System.out.println("5. Visualizza chiamate effettuate");
        System.out.println("6. Azzera chiamate");
        System.out.println("7. Spegni");
        System.out.print("Seleziona l'effetto da compiere: ");
            
            while (acceso) {

            effetto = sc.nextLine();
            switch (effetto) {

                case "1":
                    System.out.println("Si effettuano ricariche da: 5, 10 o 25€");
                    System.out.print("Digiti l'importo richiesto: ");
                    double importo = sc.nextDouble();
                    cellulare.Ricarica(importo);
                    break;
                    
                case "2":
                    System.out.print("Costo tariffa al minuto (in centesimi): ");
                    double centesimi = sc.nextDouble();
                    cellulare.impostaTariffa(centesimi);
                    break;
                    
                case "3":
                	cellulare.Chiamata();
                    break;
                    
                case "4":
                	cellulare.visualizzaCredito();
                    break;
                    
                case "5":
                	cellulare.visualizzaChiamate();
                	break;
                	
                case "6":
                	cellulare.azzeraChiamate();
                	break;
                	
                case "7":
                	acceso = false;
                	break;
                	
               default:
            	   System.out.println(" ");
            	   break;
                	
            }
        }

        sc.close();
        System.exit(0);
    }
}
