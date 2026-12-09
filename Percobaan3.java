import java.util.Scanner;

public class Percobaan3 {
    // Fungsi static bernama hitungLaba dengan tipe data return berupa double,
    // parameter variabel saldo berjenis double, dan variabel tahun berjenis int
    static double hitungLaba(double saldo, int tahun) {
        // Pada tahun ke-0, belum ada bunga yang diperoleh sehingga hanya mengembalikan
        // nilai saldo awal
        if (tahun == 0) {
            return (saldo);
        } else {
            // Nilai 1.11 didapatkan dari (1 adalah saldo, 0.11 adalah bunga)
            // Mencetak hasil dari 1.11 * hitungLaba dengan parameter saldo dan tahun
            // dikurangi 1 hingga tahun == 0
            return (1.11 * hitungLaba(saldo, tahun - 1));
        }
    }

    // Fungsi static bernama hitungLabaDinamis dengan tipe data double yang menerima
    // input parameter saldo dan persentase laba secara fleksibel
    static double hitungLabaDinamis(double saldo, int tahun, double persenLaba) {
        if (tahun == 0) {
            return saldo;
        } else {
            return (1 + persenLaba) * hitungLabaDinamis(saldo, tahun - 1, persenLaba);
        }
    }

    // Fungsi main untuk menerima input berupa jumlah saldo awal, tahun, dan
    // mencetak output berupa jumlah saldo akhir dan tahun
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Jumlah saldo awal: ");
        double saldoAwal = sc.nextDouble();
        System.out.print("Lamanya investasi (tahun): ");
        int tahun = sc.nextInt();

        // Mencetak output dari fungsi
        System.out.println("Jumlah saldo setelah " + tahun + " tahun dengan laba 11%: " + hitungLaba(saldoAwal, tahun));
        System.out.println("Jumlah saldo setelah " + tahun + " tahun dengan laba 5%: "
                + hitungLabaDinamis(saldoAwal, tahun, 0.05));
        System.out.println("Jumlah saldo setelah " + tahun + " tahun dengan laba 10%: "
                + hitungLabaDinamis(saldoAwal, tahun, 0.1));
        // Menutup Scanner bernama sc untuk mencegah sumber daya ditahan ketika program sudah selesai
        sc.close();
    }
}