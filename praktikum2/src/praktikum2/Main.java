package praktikum2;

public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        Animal animal = new Animal();
        Animal cat = new Cat();
        Animal duck = new Duck();
        Animal dog = new Dog();

        Speaker speaker = new Speaker();
        speaker.tampilSuaraHewan(animal);
        speaker.tampilSuaraHewan(cat);
        speaker.tampilSuaraHewan(duck);
        speaker.tampilSuaraHewan(dog);
    }
}
