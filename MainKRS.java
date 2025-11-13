import java.util.Scanner;

public class MainKRS {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("=== SISTEM PENGISIAN KRS MAHASISWA ===");
        System.out.print("Masukkan NIM   : ");
        String nim = input.nextLine();
        System.out.print("Masukkan Nama  : ");
        String nama = input.nextLine();

       
        Mahasiswa mhs = new Mahasiswa(nim, nama);

        boolean lanjut = true;
        while (lanjut) {
            System.out.println("\n--- Input Mata Kuliah ---");
            System.out.print("Kode MK   : ");
            String kode = input.nextLine();
            System.out.print("Nama MK   : ");
            String namaMK = input.nextLine();
            System.out.print("Jumlah SKS: ");
            int sks = input.nextInt();
            input.nextLine(); 

            
            Matakuliah mk = new Matakuliah(kode, namaMK, sks);

          
            mhs.tambahMK(mk);

            System.out.print("Tambah MK lagi? (y/n): ");
            String jawab = input.nextLine();
            if (jawab.equalsIgnoreCase("n")) {
                lanjut = false;
            }
        }

        
        mhs.tampilkanKRS();

        input.close();
    }
}
