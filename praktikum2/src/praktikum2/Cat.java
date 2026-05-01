package praktikum2;

public class Cat extends Animal {
    public Cat() {
        super.nama = "Abdul Jaffar";
    }
    
    @Override
    public void sound() {
        System.out.println(super.nama + " Miaww");
    }
}
