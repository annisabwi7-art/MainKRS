import java.util.ArrayList;

public class Mahasiswa {
    private String nim;
    private String nama;
    private ArrayList<Matakuliah> daftarMK;
    private int totalSKS;

    public Mahasiswa(String nim, String nama) {
        this.nim = nim;
        this.nama = nama;
        this.daftarMK = new ArrayList<>();
        this.totalSKS = 0;
    }

    public String getNim() {
        return nim;
    }

    public String getNama() {
        return nama;
    }

    public void tambahMK(Matakuliah mk) {
        if (totalSKS + mk.getSks() <= 24) {
            daftarMK.add(mk);
            totalSKS += mk.getSks();
            System.out.println("✅ Mata kuliah " + mk.getNama() + " berhasil ditambahkan!");
        } else {
            System.out.println("❌ SKS melebihi batas maksimum (24 SKS)!");
        }
    }

    public void tampilkanKRS() {
        System.out.println("\n===== KARTU RENCANA STUDI (KRS) =====");
        System.out.println("NIM   : " + nim);
        System.out.println("Nama  : " + nama);
        System.out.println("-------------------------------------");
        System.out.printf("%-10s %-30s %s\n", "Kode", "Nama Mata Kuliah", "SKS");
        System.out.println("-------------------------------------");
        for (Matakuliah mk : daftarMK) {
            mk.tampilkanMK();
        }
        System.out.println("-------------------------------------");
        System.out.println("Total SKS yang diambil : " + totalSKS);
        System.out.println("\nTTD KPS : " + nama);
        System.out.println("=====================================\n");
    }
}
