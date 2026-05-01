package praktikum1;

public class DosenTetap extends Dosen{
    private String nip;
    private int gajiDosen;
    
    public DosenTetap(String nama, String prodi) {
        super(nama, prodi);
    }

    public String getNip() {
        return nip;
    }

    public void setNip(String nip) {
        this.nip = nip;
    }

    public int getGajiDosen() {
        return gajiDosen;
    }

    public void setGajiDosen(int gajiDosen) {
        this.gajiDosen = gajiDosen;
    }

    public void tambahDosenTetap(String nip, 
            // String nama, 
            // String prodi,
               int gaji) {
        this.nip = nip;
        // super.nama = nama;
        // super.prodi = prodi;
        this.gajiDosen = gaji;
    }
    
    public void tampilDosenTetap() {
        System.out.println("======================");
        System.out.println("Tampil Data Dosen Tetap");
        System.out.println("======================");
        System.out.println("NIP             : " + this.nip);
        tampilDataDosen();
        System.out.println("Gaji Dosen      : " + this.gajiDosen);
        tambilStatus();
    }
}
