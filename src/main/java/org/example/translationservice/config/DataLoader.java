package org.example.translationservice.config;

import org.example.translationservice.models.Translation;
import org.example.translationservice.repository.TranslationRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

@Configuration
public class DataLoader {

    private static final int BATCH_SIZE = 1000;
    private static final int TOTAL_RECORDS = 100_000;

    @Bean
    public CommandLineRunner loadData(TranslationRepository repo) {
        return args -> {
            Random random = new Random();
            List<String> locales = List.of("en", "fr", "es", "de", "it");
            List<String> tags = List.of("mobile", "desktop", "web", "api");

            List<Translation> batch = new ArrayList<>(BATCH_SIZE);

            for (int i = 1; i <= TOTAL_RECORDS; i++) {
                Translation t = new Translation();
                t.setTranslationKey("key_" + i);
                t.setLocale(locales.get(random.nextInt(locales.size())));
                t.setTag(tags.get(random.nextInt(tags.size())));
                t.setContent("Sample translation content number " + i);

                batch.add(t);

                if (i % BATCH_SIZE == 0) {
                    repo.saveAll(batch);
                    repo.flush();  // if repo extends JpaRepository and you want to flush persistently
                    batch.clear();
                    System.out.println("Inserted " + i + " records...");
                }
            }

            // Insert remaining if any
            if (!batch.isEmpty()) {
                repo.saveAll(batch);
                repo.flush();
                System.out.println("Inserted remaining records.");
            }

            System.out.println("Data loading complete: " + TOTAL_RECORDS + " translations inserted.");
        };
    }
}