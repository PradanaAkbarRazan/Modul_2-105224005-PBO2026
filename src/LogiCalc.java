import java.util.Scanner;

public class LogiCalc {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // User memasukkan data
        System.out.println("=== SISTEM LOGICALC FASTSEND ===");
        System.out.print("Masukkan Nama Klien: ");
        String namaKlien = input.nextLine();

        System.out.print("Masukkan Berat (Kg): ");
        double beratBarang = input.nextDouble();

        System.out.print("Masukkan Jarak (Km): ");
        int jarakTujuan = input.nextInt();

        System.out.print("Masukkan Jumlah Box: ");
        int totalBox = input.nextInt();

        // Program mengolah data
        // 1. Manajemen Armada(truk max 150 box)
        int trukPenuh = totalBox / 150;
        int sisaBox = totalBox % 150;

        // 2. Estimasi Waktu (Kecepatan 60 km/jam)
        int estimasiJam = jarakTujuan / 60;
        int estimasiMenit = jarakTujuan % 60;

        // 3. Kalkulasi Biaya
        double HargaJarak = 15000 * jarakTujuan;
        double HargaBerat = 5500 * beratBarang;
        double dasarBiaya = HargaJarak + HargaBerat;
        double asuransi = 0.035 * dasarBiaya; // Asuransi 3.5%
        double totalTagihan = dasarBiaya + asuransi;

        // Data setelah diolah
        System.out.println("\n=== RESI PENGIRIMAN ===");
        System.out.println("Klien          : " + namaKlien);
        System.out.println("Total Box      : " + totalBox + " box");
        System.out.println("Kebutuhan Armada: [" + trukPenuh + "] Truk Penuh dan sisa [" + sisaBox + "] box via Pikap.");
        System.out.println("Estimasi Waktu : [" + estimasiJam + "] Jam [" + estimasiMenit + "] Menit (Asumsi 60km/jam)");
        
        System.out.println("\n=== RINCIAN BIAYA ===");
        System.out.println("Dasar Biaya    : Rp [" + dasarBiaya + "]");
        System.out.println("Asuransi (3.5%): Rp [" + asuransi + "]");
        System.out.println("------------------------------");
        System.out.println("TOTAL BAYAR    : Rp [" + totalTagihan + "]");
        System.out.println("===================================");

        input.close();
    }
}