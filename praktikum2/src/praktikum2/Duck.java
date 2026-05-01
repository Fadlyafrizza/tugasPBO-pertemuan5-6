package praktikum2;

public class Duck extends Animal {
    public Duck() {
        super.nama = "Dapa";
    }
    
    @Override
    public void sound() {
        System.out.println(super.nama + " Bwekkk");
    }
}
