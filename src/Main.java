import java.util.Scanner;

public class Main {
    static long[] gajiArray = {5000000, 6500000, 9500000};
    static int[] pesenLemburArray = {30, 32, 34, 36, 38};
    static String[] namaGolongan = {"A", "B", "C"};

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
         try {
                String golongan = inputGolongan(input);
                int jamLembur = inputJamLembur(input);

                hitungDanTampilkanGaji(golongan, jamLembur);

            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
                input.nextLine();
            }

        input.close();
    }

    static String inputGolongan(Scanner input) throws Exception {
        String golongan;

        while (true) {
            System.out.print("Masukkan golongan (A/B/C): ");
            golongan = input.next().toUpperCase();

            switch (golongan) {
                case "A":
                case "B":
                case "C":
                    return golongan;
                default:
                    throw new Exception("Golongan '" + golongan + "' tidak valid. Masukkan A, B, atau C!");
            }
        }
    }

    static int inputJamLembur(Scanner input) throws Exception {
        System.out.print("Masukkan jam lembur: ");

        if (!input.hasNextInt()) {
            input.nextLine();
            throw new Exception("Jam lembur harus berupa angka!");
        }

        int jamLembur = input.nextInt();

        if (jamLembur < 0) {
            throw new Exception("Jam lembur tidak boleh negatif!");
        }

        return jamLembur;
    }

    static int getPesenLembur(int jamLembur) {
        if (jamLembur == 0) {
            return 0;
        } else if (jamLembur >= 5) {
            return pesenLemburArray[4];
        } else {
            return pesenLemburArray[jamLembur - 1];
        }
    }

    static long getGajiPokok(String golongan) {
        switch (golongan) {
            case "A":
                return gajiArray[0];
            case "B":
                return gajiArray[1];
            case "C":
                return gajiArray[2];
            default:
                return 0;
        }
    }

    static void hitungDanTampilkanGaji(String golongan, int jamLembur) {
        long gajiPokok = getGajiPokok(golongan);
        int pesenLembur = getPesenLembur(jamLembur);
        long gajiLembur = gajiPokok * pesenLembur / 100;
        long totalGaji = gajiPokok + gajiLembur;

        System.out.println("\n========== HASIL PERHITUNGAN GAJI ==========");
        System.out.println("Golongan       : " + golongan);
        System.out.println("Jam Lembur     : " + jamLembur + " jam");
        System.out.println("Persen Lembur  : " + pesenLembur + "%");
        System.out.println("Gaji Pokok     : Rp " + formatRupiah(gajiPokok));
        System.out.println("Gaji Lembur    : Rp " + formatRupiah(gajiLembur));
        System.out.println("Total Gaji     : Rp " + formatRupiah(totalGaji));
        System.out.println("==========================================");
    }

    static String formatRupiah(long nilai) {
        return String.format("%,d", nilai).replace(",", ".");
    }
}
