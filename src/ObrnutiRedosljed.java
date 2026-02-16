import java.util.Scanner;

public class ObrnutiRedosljed {
    public static void main(String... args){
        Scanner unos = new Scanner(System.in);
        System.out.println("Unesite recenicu: ");
        String recenica = unos.nextLine();
        System.out.printf("Unijeli ste recenicu: %s%n", recenica);
        String[] poljaStringa = recenica.split(" ");
        for(int i = poljaStringa.length - 1; i >= 0; i--){
        System.out.print(poljaStringa[i] + " ");

        }

    }
}
