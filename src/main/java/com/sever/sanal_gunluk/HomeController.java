package com.sever.sanal_gunluk;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/")
    public String anaSayfa(Model model) {
        List<GunlukOzet> gunlukler = List.of(
            new GunlukOzet("8 Aralık 2026", "Kod yazmaya başladım",
                "Bugün ilk web sayfamı gördüm, çok heyecanlıydım."),
            new GunlukOzet("7 Aralık 2026", "Zor bir gün",
                "Kurulum biraz uğraştırdı ama sonunda her şey çalıştı."),
            new GunlukOzet("6 Aralık 2026", "Sakin bir akşam",
                "Çay içip bir şeyler okudum, kafam dinlendi.")
        );

        model.addAttribute("baslik", "Sanal Günlüğüm");
        model.addAttribute("karsilama", "Bugün neler yaptın?");
        model.addAttribute("gunlukler", gunlukler);
        return "index";
    }

    @GetMapping("/hakkinda")
    public String hakkinda() {
        return "hakkinda";
    }
}