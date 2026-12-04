import java.util.Scanner;
public class Kafe15 {

     public static void Menu(String namaPelanggan, boolean isMember) {
        System.out.println("Selamat datang, " + namaPelanggan + "!");

        if (isMember) {
            System.out.println("Anda adalah member, dapatkan diskon 10% untuk setiap pembelian!");
        }

        System.out.println("\n===== MENU RESTO KAFE =====");
        System.out.println("1. Kopi Hitam - Rp15.000");
        System.out.println("2. Cappuccino - Rp20.000");
        System.out.println("3. Latte - Rp22.000");
        System.out.println("4. Teh Tarik - Rp12.000");
        System.out.println("5. Roti Bakar - Rp10.000");
        System.out.println("6. Mie Goreng - Rp18.000");
        System.out.println("===========================");
    }

    public static int hitungTotalHargaNoAbsen(int pilihanMenu, int banyakItem) {
        int[] hargaItems = {15000, 20000, 22000, 12000, 10000, 18000};

        int hargaTotal = hargaItems[pilihanMenu - 1] * banyakItem;

        return hargaTotal;
    }

    public static int hitungDiskon(int total, String kodePromo, boolean isMember) {
        int persenDiskon = 0;

        if (kodePromo.equalsIgnoreCase("DISKON50")) {
            persenDiskon += 50;
        } else if (kodePromo.equalsIgnoreCase("DISKON30")) {
            persenDiskon += 30;
        } else if (!kodePromo.equalsIgnoreCase("TIDAK")) {
            System.out.println("Kode promo invalid");
        }

        if (isMember) {
            persenDiskon += 10;
        }

        int diskon = total * persenDiskon / 100;

        return diskon;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String namaPelanggan;
        String statusMember;
        boolean ismemeber;

        System.out.println("Masukkan nama pelanggan: ");
        namaPelanggan = sc.nextLine();
        System.out.println("Apakah anda member? (yes/no): ");
        statusMember = sc.nextLine();
        ismemeber = statusMember.equalsIgnoreCase("yes");

        Menu(null, false);

        System.out.print("\nMasukkan jumlah jenis menu yang dipesan: ");
        int jumlahJenis = sc.nextInt();

        int totalBayar = 0;

        for (int i = 1; i <= jumlahJenis; i++) {
            System.out.println("\nPesanan ke-" + i);

            System.out.print("Masukkan nomor menu: ");
            int pilihanMenu = sc.nextInt();

            if (pilihanMenu < 1 || pilihanMenu > 6) {
                System.out.println("Menu tidak tersedia");
                continue;
            }

            System.out.print("Masukkan banyak item: ");
            int banyakItem = sc.nextInt();

            if (banyakItem <= 0) {
                System.out.println("Jumlah item tidak valid");
                continue;
            }

            int subtotal = hitungTotalHargaNoAbsen(pilihanMenu, banyakItem);

            totalBayar += subtotal;
        }

        sc.nextLine();

        System.out.print("\nMasukkan kode promo (DISKON50/DISKON30/TIDAK): ");
        String kodePromo = sc.nextLine();

        boolean isMember = true;

        int diskon = hitungDiskon(totalBayar, kodePromo, isMember);

        int totalAkhir = totalBayar - diskon;

        System.out.println("\n===== STRUK PEMBAYARAN =====");
        System.out.println("Nama pelanggan : " + namaPelanggan);
        System.out.println("Total harga    : Rp" + totalBayar);
        System.out.println("Besar diskon   : Rp" + diskon);
        System.out.println("Total dibayar  : Rp" + totalAkhir);
        System.out.println("============================");
        
        sc.close();
    }
}
