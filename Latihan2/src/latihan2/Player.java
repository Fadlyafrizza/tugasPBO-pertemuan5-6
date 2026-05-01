/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package latihan2;

import latihan2.entity.Hero;

/**
 *
 * @author afrizza
 */
public class Player {
    private final int level = 1;
    private String nama;
    private Hero hero;

    public Player(String nama, Hero hero) {
        this.nama = nama;
        this.hero = hero;
    }
    
    public int getLevel () {
        return level;
    }
    
    public void tampilHero() {
        System.out.println("tampil status hero".toUpperCase());
        System.out.println("==============================");
        System.out.println("Nama Character  : " + this.nama);
        System.out.println("Level Character : " + this.level);
        System.out.println("Nama JOB        : " + hero.getJob());
        System.out.println("Weapon JOB      : " + hero.getWeapon());
        System.out.println("Health Poin     : " + hero.getHealth());
        System.out.println("Magic Poin      : " + hero.getMagic());
        System.out.println("Power           : " + hero.getPower());
        System.out.println("Defend          : " + hero.getDefend());
        System.out.println("Hero menyerang musuh menggunakan " 
                + hero.getWeapon()
                + " Dengan Power "
                + hero.getPower());
    }
    
}
