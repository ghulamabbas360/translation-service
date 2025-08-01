package org.example.translationservice.service;

import org.example.translationservice.models.Translation;
import org.example.translationservice.repository.TranslationRepository;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

@Service
public class TranslationService {
    private final TranslationRepository repo;
    public TranslationService(TranslationRepository repo) { this.repo = repo; }

    public Translation create(Translation t) { return repo.save(t); }
    public Translation update(Long id, Translation t) {
        Translation existing = repo.findById(id).orElseThrow();
        existing.setContent(t.getContent());
        existing.setTag(t.getTag());
        return repo.save(existing);
    }
    public List<Translation> search(String key, String locale, String tag, String content) {
        return repo.searchNative(key, locale, tag, content);
    }

    public Map<String, Map<String,String>> exportAllByLocale() {
        List<Translation> all = repo.findAll();
        Map<String, Map<String, String>> result = new HashMap<>();
        for (Translation t : all) {
            result
                    .computeIfAbsent(t.getLocale(), l -> new TreeMap<>())
                    .put(t.getTranslationKey(), t.getContent());
        }
        return result;
    }
}
