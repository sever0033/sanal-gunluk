package com.sever.sanal_gunluk;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "kullanicilar")
public class User extends BaseEntity {

    @Column(unique = true, nullable = false)
    private String kullaniciAdi;

    @Column(nullable = false)
    private String sifre;

    protected User() {
    }

    public User(String kullaniciAdi, String sifre) {
        this.kullaniciAdi = kullaniciAdi;
        this.sifre = sifre;
    }

    public String getKullaniciAdi() {
        return kullaniciAdi;
    }

    public String getSifre() {
        return sifre;
    }
}