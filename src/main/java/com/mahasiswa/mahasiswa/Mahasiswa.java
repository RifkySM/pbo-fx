package com.mahasiswa.mahasiswa;

import java.util.Arrays;
import java.util.Date;

public class Mahasiswa {
    private String nama, nim, jurusan;
    private int umur;
    private Date tglLahir;
    private String[] skills;

    // Constructor lengkap
    public Mahasiswa(String nama, String nim, String jurusan, int umur, Date tglLahir, String[] skills) {
        setNama(nama);
        setNim(nim);
        setJurusan(jurusan);
        setUmur(umur);
        setTglLahir(tglLahir);
        setSkills(skills);
    }

    // Getter & Setter dengan validasi dan defensive copy
    public String getNama() { return nama; }
    public void setNama(String nama) {
        if (nama == null || nama.trim().isEmpty())
            throw new IllegalArgumentException("Nama tidak boleh kosong!");
        if (!nama.matches("[a-zA-Z ]+"))
            throw new IllegalArgumentException("Nama hanya boleh huruf!");
        this.nama = nama;
    }

    public String getNim() { return nim; }
    public void setNim(String nim) {
        if (nim == null || nim.trim().isEmpty())
            throw new IllegalArgumentException("NIM tidak boleh kosong!");
        this.nim = nim;
    }

    public String getJurusan() { return jurusan; }
    public void setJurusan(String jurusan) {
        if (jurusan == null || jurusan.trim().isEmpty())
            throw new IllegalArgumentException("Jurusan tidak boleh kosong!");
        if (jurusan.length() < 3)
            throw new IllegalArgumentException("Jurusan minimal 3 karakter!");
        this.jurusan = jurusan;
    }

    public int getUmur() { return umur; }
    public void setUmur(int umur) {
        if (umur <= 0)
            throw new IllegalArgumentException("Umur harus lebih dari 0!");
        this.umur = umur;
    }

    public Date getTglLahir() {
        return tglLahir == null ? null : new Date(tglLahir.getTime());
    }
    public void setTglLahir(Date tglLahir) {
        if (tglLahir == null)
            throw new IllegalArgumentException("Tanggal lahir tidak boleh kosong!");
        this.tglLahir = new Date(tglLahir.getTime());
    }

    public String[] getSkills() {
        return skills == null ? new String[0] : Arrays.copyOf(skills, skills.length);
    }
    public void setSkills(String[] skills) {
        this.skills = (skills == null) ? new String[0] : Arrays.copyOf(skills, skills.length);
    }

    // Metode tampilkan info
    public String tampilkanInfo() {
        return String.format(
                "Nama    : %s%nNIM     : %s%nJurusan : %s%nUmur    : %d%nTanggal Lahir : %s%nSkills  : %s",
                nama, nim, jurusan, umur, tglLahir, String.join(", ", skills)
        );
    }
}
