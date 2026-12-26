package com.sever.sanal_gunluk;

import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataYukleyici implements CommandLineRunner {

    private final EntryRepository entryRepository;
    private final UserRepository userRepository;
    private final CommentRepository commentRepository;
    private final PasswordEncoder passwordEncoder;

    public DataYukleyici(EntryRepository entryRepository,
                         UserRepository userRepository,
                         CommentRepository commentRepository,
                         PasswordEncoder passwordEncoder) {
        this.entryRepository = entryRepository;
        this.userRepository = userRepository;
        this.commentRepository = commentRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {
        if (userRepository.count() == 0) {
            User ayse = userRepository.save(new User("ayse", passwordEncoder.encode("1234")));
            User mehmet = userRepository.save(new User("mehmet", passwordEncoder.encode("1234")));

           

            Entry e1 = new Entry("Kod yazmaya başladım",
                    "Bugün ilk web sayfamı gördüm, çok heyecanlıydım.", true);
            e1.setYazar(ayse);
            entryRepository.save(e1);

            Entry e2 = new Entry("Zor bir gün",
                    "Kurulum biraz uğraştırdı ama sonunda her şey çalıştı.", true);
            e2.setYazar(ayse);
            entryRepository.save(e2);

            Entry e3 = new Entry("Sakin bir akşam",
                    "Çay içip bir şeyler okudum, kafam dinlendi.", true);
            e3.setYazar(mehmet);
            entryRepository.save(e3);

            commentRepository.save(new Comment("Çok güzel yazmışsın!", e1, mehmet));
            commentRepository.save(new Comment("Devamını bekliyorum.", e1, mehmet));
            commentRepository.save(new Comment("Geçmiş olsun, sonunda oldu.", e2, mehmet));
        }
    }
}