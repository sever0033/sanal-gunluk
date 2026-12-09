package com.sever.sanal_gunluk;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;

@Entity
public class Entry extends BaseEntity {

    private String baslik;

    @Column(length = 5000)
    private String metin;

    private boolean herkeseAcik;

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

    public String getMetin() {
        return metin;
    }

    public boolean isHerkeseAcik() {
        return herkeseAcik;
    }
}