package com.sever.sanal_gunluk;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;

@Entity
public class Entry extends BaseEntity {

    private String baslik;

    @Column(length = 5000)
    private String metin;

    private boolean herkeseAcik;

    @ManyToOne
    private User yazar;

    protected Entry() {
    }

    public Entry(String baslik, String metin, boolean herkeseAcik) {
        this.baslik = baslik;
        this.metin = metin;
        this.herkeseAcik = herkeseAcik;
    }

    public String getBaslik() {
        return baslik;
    }

    public void setBaslik(String baslik) {
        this.baslik = baslik;
    }

    public String getMetin() {
        return metin;
    }

    public void setMetin(String metin) {
        this.metin = metin;
    }

    public boolean isHerkeseAcik() {
        return herkeseAcik;
    }

    public void setHerkeseAcik(boolean herkeseAcik) {
        this.herkeseAcik = herkeseAcik;
    }

    public User getYazar() {
        return yazar;
    }

    public void setYazar(User yazar) {
        this.yazar = yazar;
    }
}