package com.example.demo.controllers;

import com.example.demo.jooq.tables.records.OsobaRecord;
import com.example.demo.services.OsobaService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/osoby")
@RequiredArgsConstructor
public class OsobaController {

    private final OsobaService osobaService;

    @GetMapping
    public ResponseEntity<List<OsobaRecord>> getAllOsoby() {
        return ResponseEntity.ok(osobaService.getAllOsoby());
    }

    @PostMapping
    public ResponseEntity<OsobaRecord> createOsoba(@RequestBody OsobaRequest request) {
        return ResponseEntity.ok(osobaService.createOsoba(request.jmeno()));
    }

    public record OsobaRequest(String jmeno) {}
}