package Tugas2;
public class Mahasiswa {
    
    private String nama;
    private long nim;
    private String jurusan;
    private double ipk;

    public Mahasiswa() {
        this.nama = "-";
        this.nim = 0;
        this.jurusan = "-";
        this.ipk = 0.0;
    }

    public Mahasiswa(String nama, long nim, String jurusan, double ipk) {
        this.nama = nama;
        this.nim = nim;
        this.jurusan = jurusan;
        this.ipk = ipk;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public long getNim() {
        return nim;
    }

    public void setNim(long nim) {
        this.nim = nim;
    }

    public String getJurusan() {
        return jurusan;
    }

    public void setJurusan(String jurusan) {
        this.jurusan = jurusan;
    }

    public double getIpk() {
        return ipk;
    }

    public void setIpk(double ipk) {
        this.ipk = ipk;
    }

    public void tampilkanInfo() {
        System.out.println("__________________________________________");
        System.out.println("       DATA MAHASISWA             ");
        System.out.println("__________________________________________");
        System.out.println("Nama            : " + nama);
        System.out.println("NIM             : " + nim);
        System.out.println("Jurusan         : " + jurusan);
        System.out.println("IPK             : " + ipk);
        System.out.println("Status          : " + getPredikat());
        System.out.println("__________________________________________");
    }

    public String getPredikat() {
        if (ipk >= 3.51) {
            return "Cumlaude";
        } else if (ipk >= 3.01) {
            return "Sangat Memuaskan";
        } else if (ipk >= 2.76) {
            return "Memuaskan";
        } else {
            return "Cukup";
        }
    }

    public double hitungUKT(int semester) {
        double uktPerSemester = 3500000;
        return uktPerSemester * semester;
    }

}