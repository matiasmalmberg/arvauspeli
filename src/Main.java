import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner myObj = new Scanner(System.in);

        int counter = 0;
        String vastaus = "Matias";

        while (true) {
            System.out.println("Arvaa nimi, jos haluat lopettaa kirjoita loppu.");

            String arvaus = myObj.nextLine();

            if (arvaus .equalsIgnoreCase("loppu")) {

                System.out.println("Arvasit " + counter + " kertaa." );
                break;
            }

            counter++;

            if (arvaus.equals(vastaus)) {
                
                System.out.println("Onnittelut arvasit oikein");
                System.out.println("Arvasit " + counter + " kertaa." );
                break;
            }
        }
    }
}
