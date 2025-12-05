import java.util.Locale;
import java.util.Scanner;

public class Difference {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		int A = sc.nextInt();
		int B = sc.nextInt();
		int C = sc.nextInt();
		int D = sc.nextInt();
		
		int result = (A * B - C * D);
		
		System.out.print("DIFFERENCE = "+ result);
		
		sc.close();
	}

}
