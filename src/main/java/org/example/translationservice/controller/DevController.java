package org.example.translationservice.controller;

import org.example.translationservice.service.MockDataService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/dev")
public class DevController {

    private final MockDataService mockDataService;

    public DevController(MockDataService mockDataService) {
        this.mockDataService = mockDataService;
    }

    @PostMapping("/populate")
    public ResponseEntity<String> populateMockData(@RequestParam(defaultValue = "100000") int count) {
        mockDataService.generateMockTranslations(count);
        return ResponseEntity.ok("Inserted " + count + " fake translations");
    }
}