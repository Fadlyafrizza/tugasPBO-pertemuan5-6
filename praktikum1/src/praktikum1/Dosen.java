package praktikum1;

public class Dosen {
    
    protected String nama, prodi;
    
    public Dosen(String nama, String prodi) {
        this.nama = nama;
        this.prodi = prodi;
    }
    
    public void tambilStatus() {
        System.out.println(this.nama + " , Merupakan Dosen yang mengajar di UNIKOM\n");
    }
    
    public void tampilDataDosen() {
        System.out.println("Nama Dosen      : " + this.nama);
        System.out.println("Program Studi   : " + this.prodi);
    }
}