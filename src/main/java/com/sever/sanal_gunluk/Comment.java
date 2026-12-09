package com.sever.sanal_gunluk;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "yorumlar")
public class Comment extends BaseEntity {

    @Column(length = 1000)
    private String metin;

    @ManyToOne
    private Entry gunluk;

    @ManyToOne
    private User yazar;

    protected Comment() {
    }

    public Comment(String metin, Entry gunluk, User yazar) {
        this.metin = metin;
        this.gunluk = gunluk;
        this.yazar = yazar;
    }

    public String getMetin() {
        return metin;
    }

    public Entry getGunluk() {
        return gunluk;
    }

    public User getYazar() {
        return yazar;
    }
}