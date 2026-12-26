package com.sever.sanal_gunluk;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class KayitController {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public KayitController(UserRepository userRepository,
                           PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @GetMapping("/kayit")
    public String kayitForm() {
        return "kayit";
    }

    @PostMapping("/kayit")
    public String kayitOl(@RequestParam String kullaniciAdi,
                          @RequestParam String sifre,
                          Model model) {
        if (userRepository.existsByKullaniciAdi(kullaniciAdi)) {
            model.addAttribute("hata", "Bu kullanıcı adı zaten alınmış.");
            return "kayit";
        }
        userRepository.save(new User(kullaniciAdi, passwordEncoder.encode(sifre)));
        return "redirect:/";
    }
}