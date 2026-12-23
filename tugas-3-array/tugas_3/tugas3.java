import java.util.Scanner;

public class tugas3 {
  public static void main(String[] args) {
    // DEKLARASI dan INISIASI//

    // array gaji pokok berdasarkan golongan : A, B dan Cs
    int[] gajiGolongan = {5000000, 6500000, 9500000};
    // array persen lembur berdasarkan jam lembur
    int[] persenLembur = {30, 32, 34, 36, 38};

    Scanner input = new Scanner(System.in);

    // INPUT DATA //

    // mencetak data sebelum menginput golongan gaji
    System.out.print("Masukkan golongan karyawan (A/B/C):");
    // input golongan
    String golongan = input.next().toUpperCase();

    // menginput data sebelum menginput jam lembur
    System.out.print("Masukkan jumlah jam lembur:");
    // input jam lembur
    int jamLembur = input.nextInt();

    int indexGolongan = -1;

    // MENENTUKAN INDEX ARRAY GAJI BERDASARKAN GOLONGAN 
    if (golongan.equals("A")) {
      indexGolongan = 0;
    } else if (golongan.equals("B")) {
      indexGolongan = 1; 
    } else if (golongan.equals("C")) {
      indexGolongan = 2;
    } else {
      System.out.println("Golongan tidak valid");
      return; 
    }

    // ambil gaji pokok dari array
    int gajiPokok = gajiGolongan[indexGolongan]; // pakai array, bukan method


    // MENENTUKAN PERSEN LEMBUR BERDASARKAN JAM LEMBUR
    int persen = 0;
    if (jamLembur == 1) {
      persen = persenLembur[0];
    } else if (jamLembur == 2) {
      persen = persenLembur[1];
    } else if (jamLembur == 3) {
      persen = persenLembur[2];
    } else if (jamLembur == 4) {
      persen = persenLembur [3];
     } else if (jamLembur == 5) {
      persen = persenLembur [4];
     }

    // MENGHITUNG GAJI LEMBUR
    double gajiLembur =(persen / 100.0) * gajiPokok;
    // MENGHITUNG TOTAL PENGHASILAN
    double totalPenghasilan = gajiPokok + gajiLembur;

    // MENCETAK OUTPUT 
    System.out.println("Gaji Pokok: RP " + gajiPokok);
    System.out.println("Gaji Lembur: RP " + gajiLembur);
    System.out.println("Total Penghasilan: RP " + totalPenghasilan);
    
  }
}