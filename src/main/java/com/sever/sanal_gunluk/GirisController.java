package com.sever.sanal_gunluk;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class GirisController {

    @GetMapping("/giris")
    public String girisForm() {
        return "giris";
    }
}