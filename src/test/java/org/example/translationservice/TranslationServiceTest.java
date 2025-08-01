package org.example.translationservice;

import org.example.translationservice.models.Translation;
import org.example.translationservice.repository.TranslationRepository;
import org.example.translationservice.service.TranslationService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.*;

class TranslationServiceTest {

    private TranslationRepository repo;
    private TranslationService service;

    @BeforeEach
    void setUp() {
        repo = mock(TranslationRepository.class);
        service = new TranslationService(repo);
    }

    @Test
    void testCreate() {
        Translation t = new Translation();
        t.setTranslationKey("greeting");
        t.setLocale("en");
        t.setContent("Hello");

        when(repo.save(t)).thenReturn(t);

        Translation result = service.create(t);
        assertEquals("Hello", result.getContent());
        verify(repo, times(1)).save(t);
    }

    @Test
    void testSearch() {
        List<Translation> expected = List.of(new Translation());
        when(repo.searchNative("key", "en", "mobile", "Hello")).thenReturn(expected);

        List<Translation> result = service.search("key", "en", "mobile", "Hello");
        assertEquals(1, result.size());
        verify(repo).searchNative("key", "en", "mobile", "Hello");
    }

    @Test
    void testExportAllByLocale() {
        Translation t1 = new Translation();
        t1.setLocale("en");
        t1.setTranslationKey("hello");
        t1.setContent("Hello");

        Translation t2 = new Translation();
        t2.setLocale("fr");
        t2.setTranslationKey("hello");
        t2.setContent("Bonjour");

        when(repo.findAll()).thenReturn(List.of(t1, t2));

        Map<String, Map<String, String>> result = service.exportAllByLocale();

        assertTrue(result.containsKey("en"));
        assertTrue(result.containsKey("fr"));
        assertEquals("Bonjour", result.get("fr").get("hello"));
        verify(repo).findAll();
    }
}