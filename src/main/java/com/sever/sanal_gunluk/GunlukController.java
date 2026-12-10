package com.sever.sanal_gunluk;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class GunlukController {

    private final EntryRepository entryRepository;
    private final UserRepository userRepository;

    public GunlukController(EntryRepository entryRepository,
                            UserRepository userRepository) {
        this.entryRepository = entryRepository;
        this.userRepository = userRepository;
    }

    @GetMapping("/yeni")
    public String yeniForm() {
        return "yeni";
    }

    @PostMapping("/yeni")
    public String kaydet(@RequestParam String baslik,
                         @RequestParam String metin,
                         @RequestParam(defaultValue = "false") boolean herkeseAcik) {
        Entry entry = new Entry(baslik, metin, herkeseAcik);
        entry.setYazar(userRepository.findByKullaniciAdi("ayse").orElseThrow());
        entryRepository.save(entry);
        return "redirect:/";
    }

    @PostMapping("/sil/{id}")
    public String sil(@PathVariable Long id) {
        entryRepository.deleteById(id);
        return "redirect:/";
    }
}