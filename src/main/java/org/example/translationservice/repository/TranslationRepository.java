package org.example.translationservice.repository;

import org.example.translationservice.models.Translation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface TranslationRepository extends JpaRepository<Translation, Long> {
    List<Translation> findByTranslationKey(String key);
    List<Translation> findByLocale(String locale);
    List<Translation> findByTag(String tag);
    @Query("SELECT t FROM Translation t WHERE LOWER(t.content) LIKE LOWER(CONCAT('%', :q, '%'))")
    List<Translation> searchByContent(@Param("q") String query);
    List<Translation> findByTranslationKeyAndLocale(String key, String locale);
    @Query(value = """
        SELECT * FROM translation t
        WHERE (:key IS NULL OR t.translation_key = :key)
          AND (:locale IS NULL OR t.locale = :locale)
          AND (:tag IS NULL OR t.tag = :tag)
          AND (:content IS NULL OR LOWER(t.content) LIKE LOWER(CONCAT('%', :content, '%')))
        """, nativeQuery = true)
    List<Translation> searchNative(
            @Param("key") String key,
            @Param("locale") String locale,
            @Param("tag") String tag,
            @Param("content") String content
    );
}