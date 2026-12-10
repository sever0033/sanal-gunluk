package com.sever.sanal_gunluk;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    private final EntryRepository entryRepository;

    public HomeController(EntryRepository entryRepository) {
        this.entryRepository = entryRepository;
    }

    @GetMapping("/")
    public String anaSayfa(Model model) {
        model.addAttribute("baslik", "Sanal Günlüğüm");
        model.addAttribute("karsilama", "Bugün neler yaptın?");
        model.addAttribute("gunlukler", entryRepository.findAllByOrderByOlusturmaTarihiDesc());
        return "index";
    }

    @GetMapping("/hakkinda")
    public String hakkinda() {
        return "hakkinda";
    }
}