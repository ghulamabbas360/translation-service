package org.example.translationservice.controller;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import org.example.translationservice.models.Translation;
import org.example.translationservice.service.TranslationService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@SecurityRequirement(name = "bearerAuth")
@RequestMapping("/api/translations")
public class TranslationController {

    private final TranslationService svc;

    public TranslationController(TranslationService svc) {
        this.svc = svc;
    }

    // Search/List translations with optional filters (key, locale, tag, content)
    @GetMapping
    public ResponseEntity<List<Translation>> list(
            @RequestParam(required = false) String key,
            @RequestParam(required = false) String locale,
            @RequestParam(required = false) String tag,
            @RequestParam(required = false) String content
    ) {
        List<Translation> translations = svc.search(key, locale, tag, content);
        return ResponseEntity.ok(translations);
    }

    // Export all translations grouped by locale for frontend consumption
    @GetMapping("/export")
    public ResponseEntity<Map<String, Map<String, String>>> export() {
        Map<String, Map<String, String>> exported = svc.exportAllByLocale();
        return ResponseEntity.ok()
                .header("Cache-Control", "public, max-age=300")  // cache for 5 minutes
                .body(exported);
    }

    // Create new translation
    @PostMapping
    public ResponseEntity<Translation> create(@RequestBody @Valid Translation translation) {
        Translation created = svc.create(translation);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    // Update existing translation by id
    @PutMapping("/{id}")
    public ResponseEntity<Translation> update(
            @PathVariable Long id,
            @RequestBody @Valid Translation translation
    ) {
        Translation updated = svc.update(id, translation);
        return ResponseEntity.ok(updated);
    }
}