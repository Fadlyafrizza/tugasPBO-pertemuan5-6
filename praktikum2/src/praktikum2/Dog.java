package praktikum2;

public class Dog extends Animal {
    public Dog() {
        super.nama = "Kevin";
    }
    
    @Override
    public void sound() {
        System.out.println(super.nama + " Barkk");
    }
}
