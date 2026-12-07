package dic07;

import java.util.ArrayList;
import java.util.Scanner;

public class ElencoNomi {
	
	ArrayList<String> nomi = new ArrayList<>();
	Scanner input = new Scanner(System.in);
	
	public void inserisciNomi() {
		System.out.println("Inserisci un nome (Scrivi 'stop' per finire):");
		String nome = input.nextLine();
		
		while (! nome.equalsIgnoreCase("stop")) {
			nomi.add(nome);
			System.out.println("Inserisci un nome (Scrivi 'stop' per finire):");
			nome = input.nextLine();
		}
	}
	
	public void stampaNomi() {
		System.out.println("Nomi inseriti: ");
		for (int i = 0; i < nomi.size(); i++) {
			System.out.println(nomi.get(i));
		}
	}
}
