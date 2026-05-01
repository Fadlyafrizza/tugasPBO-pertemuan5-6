/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package latihan2;

import java.util.Scanner;
import latihan2.entity.Hero;

/**
 *
 * @author afrizza
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println(upperCase("create charcter game anda"));
        System.out.println("=====================");

        System.out.print("Masukkan Nama Charcter Anda : ");
        String nama = scanner.next();
        System.out.println("Pilih Job Character ANDA :");
        System.out.println(upperCase("1) knight\n"
                + "2) archer \n"
                + "3) wizard"));
        System.out.print("pilih job [1/2/3] : ".toUpperCase());
        int pilihHero = scanner.nextInt();
        System.out.println("");

        Hero hero = null;

        boolean looping = true;

        while (looping) {
            if (pilihHero == 1) {
                hero = new Knight();
                looping = false;
            } else if (pilihHero == 2) {
                hero = new Archer();
                looping = false;
            } else if (pilihHero == 3) {
                hero = new Wizard();
                looping = false;
            }
        }

        Player player = new Player("Fadly", hero);
        player.tampilHero();

    }

    private static String upperCase(String text) {
        return text.toUpperCase();
    }

}
