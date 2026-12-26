package com.sever.sanal_gunluk;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class KullaniciServisi implements UserDetailsService {

    private final UserRepository userRepository;

    public KullaniciServisi(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String kullaniciAdi)
            throws UsernameNotFoundException {
        User kullanici = userRepository.findByKullaniciAdi(kullaniciAdi)
                .orElseThrow(() -> new UsernameNotFoundException("Kullanıcı bulunamadı"));

        return org.springframework.security.core.userdetails.User
                .withUsername(kullanici.getKullaniciAdi())
                .password(kullanici.getSifre())
                .roles("USER")
                .build();
    }
}