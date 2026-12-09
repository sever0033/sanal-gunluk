package com.sever.sanal_gunluk;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataYukleyici implements CommandLineRunner {

    private final EntryRepository entryRepository;

    public DataYukleyici(EntryRepository entryRepository) {
        this.entryRepository = entryRepository;
    }

    @Override
    public void run(String... args) {
        if (entryRepository.count() == 0) {
            entryRepository.save(new Entry("Kod yazmaya başladım",
                    "Bugün ilk web sayfamı gördüm, çok heyecanlıydım.", true));
            entryRepository.save(new Entry("Zor bir gün",
                    "Kurulum biraz uğraştırdı ama sonunda her şey çalıştı.", true));
            entryRepository.save(new Entry("Sakin bir akşam",
                    "Çay içip bir şeyler okudum, kafam dinlendi.", true));
        }
    }
}