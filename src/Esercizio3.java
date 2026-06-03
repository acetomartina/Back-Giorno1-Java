public class Esercizio3 {
    public static void main(String[] args) {

        double risultato = perimetroRettangolo(10.5, 12.5);
        System.out.println(risultato);

        int numeroPariODispari = pariDispari(4);
        System.out.println(numeroPariODispari);

        double areaTriangolo = perimetroTriangolo(3.5, 4.5, 5.5);
        System.out.println(areaTriangolo);

    }

    public static double perimetroRettangolo(double lato1, double lato2) {
        return (lato1 + lato2) * 2;

    }

    public static int pariDispari(int numero) {
        if (numero % 2 == 0) {
            System.out.println("Numero pari");
            return 0;
        }
        System.out.println("Numero dispari");
        return 1;
    }

    public static double perimetroTriangolo(double lato1, double lato2, double lato3) {
        double s = (lato1 + lato2 + lato3) / 2;
        System.out.println("L'area del triangolo è:");
        return Math.sqrt(s * (s - lato1) * (s - lato2) * (s - lato3));
    }


}
