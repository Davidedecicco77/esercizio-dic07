package dic07;

public class Fibonacci {
	public void mostraSequenza() {
		int primo = 0;
		int secondo = 1;
		
		System.out.print(primo + " ");
		
		while (secondo <= 100) {
			System.out.print(secondo + " ");
			int somma = primo + secondo;
			primo = secondo;
			secondo = somma;
		}
	}
}
