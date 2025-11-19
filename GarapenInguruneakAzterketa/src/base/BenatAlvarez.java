package base;

import java.util.Scanner;

public class BenatAlvarez {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double saldo = 0.0;
        boolean irtenda = false;
        int aukera;

        System.out.println("=== BANKUKO KONTUEN KUDEATZAILEA ===");
        System.out.println("Ongi etorri zure banku digitalera.");

        while (!irtenda) {
            System.out.println("\nOraingo saldoa: " + saldo + " €");
            System.out.println("1. Dirua sartu");
            System.out.println("2. Dirua atera");
            System.out.println("3. Saldoa kontsultatu");
            System.out.println("4. Irten");
            System.out.print("Aukeratu aukera bat: ");
            aukera = sc.nextInt();

            switch (aukera) {
                case 1:
                    System.out.print("Sartu sartu beharreko zenbatekoa: ");
                    double sarrera = sc.nextDouble();
                    saldo = saldo + sarrera;
                    System.out.println("Sartu duzu " + sarrera + " €. Saldo berria: " + saldo + " €");
                    break;

                case 2:
                    System.out.print("Sartu atera beharreko zenbatekoa: ");
                    double ateratzea = sc.nextDouble();
                    if (ateratzea <= saldo) {
                        saldo = saldo - ateratzea;
                        System.out.println("Atera duzu " + ateratzea + " €. Saldo berria: " + saldo + " €");
                    } else {
                        System.out.println("Saldoa ez da nahikoa.");
                    }
                    break;

                case 3:
                    System.out.println("Zure oraingo saldoa hauxe da: " + saldo + " €");
                    break;

                case 4:
                    irtenda = true;
                    System.out.println("Eskerrik asko Kontu Kudeatzailea erabiltzeagatik. Laster arte!");
                    break;

                default:
                    System.out.println("Aukera baliogabea. Saiatu berriro.");
                    break;
            }
        }

        sc.close();
    }
}