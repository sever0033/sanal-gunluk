package com.sever.sanal_gunluk;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface EntryRepository extends JpaRepository<Entry, Long> {

    List<Entry> findAllByOrderByOlusturmaTarihiDesc();
}