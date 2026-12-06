import java.util.Scanner;

public class OrariJavor {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        String[] ditet = {
            "E Hene",
            "E Marte",
            "E Merkure",
            "E Enjte",
            "E Premte",
            "E Shtune",
            "E Diel"
        };

        String[][] aktivitetet = {
            {"Mesim", "Detyra", "Pushim", "Lexim"},
            {"Mesim", "Studim", "Pushim", "Ushtrime"},
            {"Mesim", "Detyra", "Pushim", "Argetim"},
            {"Mesim", "Studim", "Pushim", "Lexim"},
            {"Mesim", "Detyra", "Pushim", "Argetim"},
            {"Pushim", "Lexim", "Sport", "Argetim"},
            {"Pushim", "Organizim", "Familje", "Pergatitje"}
        };

        String[] oraret = {
            "08:00 - 10:00",
            "10:00 - 12:00",
            "12:00 - 14:00",
            "14:00 - 16:00"
        };

        System.out.println("==================================");
        System.out.println("       ORARI PERSONAL JAVOR");
        System.out.println("==================================");

        for (int i = 0; i < ditet.length; i++) {

            System.out.println("\n" + ditet[i]);
            System.out.println("----------------------------------");

            for (int j = 0; j < aktivitetet[i].length; j++) {

                System.out.println(oraret[j] + " : " + aktivitetet[i][j]);

            }
        }

        System.out.println("\n==================================");
        System.out.println("     FUNDIT I ORARIT JAVOR!");
        System.out.println("==================================");

        scanner.close();
    }
}
