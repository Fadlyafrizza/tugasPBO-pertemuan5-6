/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package latihan2.entity;

/**
 *
 * @author afrizza
 */
public class Hero {

    protected String job, weapon;
    protected int level, health, magic, power, defend;

    public Hero(
            String job,
            String weapon,
            int health,
            int magic,
            int power,
            int defend) {
     
        this.job = job;
        this.weapon = weapon;
        this.health = health;
        this.magic = magic;
        this.power = power;
        this.defend = defend;
    }
    
    public String getJob() {
        return job;
    }
    
    public String getWeapon() {
        return weapon;
    }
    
    public int getHealth() {
        return health;
    }
    
    public int getMagic() {
        return magic;
    }
    
    public int getPower() {
        return power;
    }
    
    public int getDefend() {
        return defend;
    }

}
