package praktikum1;

public class DosenLayanan extends Dosen {
    private String homebase;
    private int gajiDosenSKS;

    public DosenLayanan(String nama, String prodi) {
        super(nama, prodi);
        
    }
    
    public String getNipHomebase() {
        return homebase;
    }

    public void setNipHomebase(String homebase) {
        this.homebase = homebase;
    }

    public int getGajiDosenSKS() {
        return gajiDosenSKS;
    }

    public void setGajiDosenSKS(int gajiDosen) {
        this.gajiDosenSKS = gajiDosen;
    }

    public void tambahDosenTetap(String homebase,
            // String nama,
            // String prodi,
            int gaji) {
        this.homebase = homebase;
        // super.nama = nama;
        // super.prodi = prodi;
        this.gajiDosenSKS = gaji;
    }

    public void tampilDosenTetap() {
        System.out.println("======================");
        System.out.println("Tampil Data Dosen Layanan");
        System.out.println("======================");
        System.out.println("Homebase Asal   : " + this.homebase);
        tampilDataDosen();
        System.out.println("Honor per SKS   : " + this.gajiDosenSKS);
        tambilStatus();
    }
}
