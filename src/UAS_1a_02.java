import java.util.Scanner;

public class UAS_1a_02 {

    static Scanner sc = new Scanner(System.in);

    static String[][] data = new String[100][6];
    static int jumlahData = 0;

    public static void main(String[] args) {
        int pilih;

        do {
            System.out.println("\n=== Sistem Pendaftaran Magang Mahasiswa ===");
            System.out.println("1. Tambah Data Magang");
            System.out.println("2. Tampilkan Semua Pendaftar Magang");
            System.out.println("3. Cari Pendaftar berdasarkan Program Studi");
            System.out.println("4. Hitung Jumlah Pendaftar untuk Setiap Status");
            System.out.println("5. Filter Pendaftar Semester 6");
            System.out.println("6. Keluar");
            System.out.print("Pilih menu (1-6): ");
            pilih = sc.nextInt();
            sc.nextLine();

            switch (pilih) {
                case 1:
                    tambahData();
                    break;
                case 2:
                    tampilSemua();
                    break;
                case 3:
                    cariProdi();
                    break;
                case 4:
                    hitungStatus();
                    break;
                case 5:
                    filterSemester();
                    break;
                case 6:
                    System.out.println("Keluar...");
                    break;

                default:
                    System.out.println("Pilihan tidak valid.");
            }

        } while (pilih != 6);
    }

    static void tambahData() {
        if (jumlahData >= 100) {
            System.out.println("Data sudah penuh.");
            return;
        }

        System.out.print("Nama Mahasiswa: ");
        data[jumlahData][0] = sc.nextLine();
        System.out.print("NIM: ");
        data[jumlahData][1] = sc.nextLine();
        System.out.print("Program Studi: ");
        data[jumlahData][2] = sc.nextLine();
        System.out.print("Perusahaan Tujuan Magang: ");
        data[jumlahData][3] = sc.nextLine();

        while (true) {
            System.out.print("Semester pengambilan magang (6 atau 7): ");
            String sem = sc.nextLine();
            if (sem.equals("6") || sem.equals("7")) {
                data[jumlahData][4] = sem;
                break;
            }
            System.out.println("Semester hanya boleh 6 atau 7!");
        }

        while (true) {
            System.out.print("Status magang (Diterima/Menunggu/Ditolak): ");
            String status = sc.nextLine();

            if (status.equalsIgnoreCase("Diterima") ||
                    status.equalsIgnoreCase("Menunggu") ||
                    status.equalsIgnoreCase("Ditolak")) {

                data[jumlahData][5] = status;
                break;
            }
            System.out.println("Status tidak valid!");
        }

        System.out.println("Data berhasil disimpan! NIM : " + data[jumlahData][1]);
        jumlahData++;
    }

    static void tampilSemua() {
        if (jumlahData == 0) {
            System.out.println("Belum ada pendaftar.");
            return;
        }

        System.out.printf("\n%-3s %-10s %-12s %-20s %-10s %-10s\n",
                "No", "Nama", "NIM", "Prodi", "Semester", "Status");

        for (int i = 0; i < jumlahData; i++) {
            System.out.printf("%-3d %-10s %-12s %-20s %-10s %-10s\n",
                    (i + 1),
                    data[i][0], data[i][1], data[i][2],
                    data[i][4], data[i][5]);
        }
    }

    static void cariProdi() {
        if (jumlahData == 0) {
            System.out.println("Belum ada pendaftar.");
            return;
        }

        System.out.print("Masukkan Program Studi: ");
        String cari = sc.nextLine();

        System.out.printf("\n%-3s %-10s %-12s %-20s %-10s %-10s\n",
                "No", "Nama", "NIM", "Prodi", "Semester", "Status");

        boolean ada = false;
        int nomor = 1;

        for (int i = 0; i < jumlahData; i++) {
            if (data[i][2].equalsIgnoreCase(cari)) {
                ada = true;
                System.out.printf("%-3d %-10s %-12s %-20s %-10s %-10s\n",
                        nomor++,
                        data[i][0], data[i][1], data[i][2],
                        data[i][4], data[i][5]);
            }
        }

        if (!ada) {
            System.out.println("Tidak ada pendaftar untuk program studi " + cari);
        }
    }

    static void hitungStatus() {
        int diterima = 0, menunggu = 0, ditolak = 0;

        for (int i = 0; i < jumlahData; i++) {
            String s = data[i][5];

            if (s.equalsIgnoreCase("Diterima"))
                diterima++;
            else if (s.equalsIgnoreCase("Menunggu"))
                menunggu++;
            else if (s.equalsIgnoreCase("Ditolak"))
                ditolak++;
        }

        System.out.println("Diterima : " + diterima);
        System.out.println("Menunggu : " + menunggu);
        System.out.println("Ditolak  : " + ditolak);
        System.out.println("Total pendaftar: " + jumlahData);
    }

    static void filterSemester() {
        if (jumlahData == 0) {
            System.out.println("Belum ada pendaftar");
            return;
        }

        System.out.println("\n ----- Daftar Mahasiswa Magang Semester 6 -----");
        System.out.printf("\n%-3s %-10s %-12s %-20s %-10s %-10s\n",
                "No", "Nama", "NIM", "Prodi", "Semester", "Status");

        boolean ada = false;
        int nomor = 1;

        for (int i = 0; i < jumlahData; i++) {
            if (data[i][4].equals("6")) {
                ada = true;
                System.out.printf("%-3d %-10s %-12s %-20s %-10s %-10s\n",
                        nomor++,
                        data[i][0], data[i][1], data[i][2],
                        data[i][4], data[i][5]);
            }
        }
        if (!ada) {
            System.out.println("Tidak ada pendaftar untuk semester 6");
        }

    }
}