package Tugas2;

public class Main {
    public static void main(String[] args) {

        Mahasiswa mhs1 = new Mahasiswa();
        mhs1.setNama("Muhammad Ridho Aqsha");
        mhs1.setNim(2410010430L);
        mhs1.setJurusan("Teknik Informatika");
        mhs1.setIpk(3.65);
        mhs1.tampilkanInfo();

        System.out.println();

        Mahasiswa mhs2 = new Mahasiswa("Go Younjung", 24100104440L, "Teknik Informatika", 3.45);
        mhs2.tampilkanInfo();

    }
}
