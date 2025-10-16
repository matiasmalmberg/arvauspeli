import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner myObj = new Scanner(System.in);

        int counter = 0;
        String vastaus = "Matias";

        while (true) {
            System.out.println("Arvaa nimi.");

            String arvaus = myObj.nextLine();
            counter++;

            if (arvaus.equals(vastaus)) {
                System.out.println("Onnittelut arvasit oikein");
                break;
            }
        }
    }
}
