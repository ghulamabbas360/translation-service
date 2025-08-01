package org.example.translationservice.service;

import org.example.translationservice.models.Translation;
import org.example.translationservice.repository.TranslationRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.UUID;

@Service
public class MockDataService {

    private final TranslationRepository repo;
    private final Random random = new Random();

    public MockDataService(TranslationRepository repo) {
        this.repo = repo;
    }

    public void generateMockTranslations(int count) {
        List<Translation> batch = new ArrayList<>();

        String[] locales = {"en", "fr", "es"};
        String[] tags = {"mobile", "desktop", "admin"};

        for (int i = 0; i < count; i++) {
            Translation t = new Translation();
            t.setTranslationKey("key_" + UUID.randomUUID().toString().substring(0, 8));
            t.setLocale(locales[random.nextInt(locales.length)]);
            t.setTag(tags[random.nextInt(tags.length)]);
            t.setContent("Sample content " + i);
            batch.add(t);
        }

        repo.saveAll(batch);
    }
}