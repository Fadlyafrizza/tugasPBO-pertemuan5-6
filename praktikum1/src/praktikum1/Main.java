package praktikum1;

public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        
        String namaDosenTetap = "Azriel";
        String prodiDosenTetap = "Teknik Informatika";
        
        DosenTetap dosenTetap = new DosenTetap(namaDosenTetap, prodiDosenTetap);
        
        String nipDosenTetap = "4112312";
        int gajiDosenTetap = 1000000000;
        
        dosenTetap.tambahDosenTetap(nipDosenTetap, gajiDosenTetap);
        dosenTetap.tampilDosenTetap();
        
        String namaDosenLayanan = "Fadly";
        String prodiDosenLayanan = "Teknik Informatika";

        DosenLayanan dosenLayanan = new DosenLayanan(namaDosenLayanan, prodiDosenLayanan);
        
        String homebaseDosenLayanan = "Univesitas Garut";
        int gajiDosenLayanan = 1000000000;
        
        dosenLayanan.tambahDosenTetap(homebaseDosenLayanan, gajiDosenLayanan);
        dosenLayanan.tampilDosenTetap();
    }
    
}
