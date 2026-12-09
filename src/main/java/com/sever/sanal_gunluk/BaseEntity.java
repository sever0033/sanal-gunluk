package com.sever.sanal_gunluk;

import java.time.LocalDateTime;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;

@MappedSuperclass
public abstract class BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDateTime olusturmaTarihi = LocalDateTime.now();

    public Long getId() {
        return id;
    }

    public LocalDateTime getOlusturmaTarihi() {
        return olusturmaTarihi;
    }
}