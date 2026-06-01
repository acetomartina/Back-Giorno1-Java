import java.util.Scanner;

public class Esercizio2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Scrivi la prima stringa");
        String prima = scanner.nextLine();
        System.out.println("Scrivi la seconda stringa");
        String seconda = scanner.nextLine();
        System.out.println("Scrivi la terza stringa");
        String terza = scanner.nextLine();
        System.out.println(prima + " " + seconda + " " + terza);
        System.out.println(terza + " " + seconda + " " + prima);
    }

}
