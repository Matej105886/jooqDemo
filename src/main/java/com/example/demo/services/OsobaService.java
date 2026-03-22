package com.example.demo.services;

import com.example.demo.jooq.tables.records.OsobaRecord;
import com.example.demo.repositories.OsobaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OsobaService {

    private final OsobaRepository osobaRepository;

    public List<OsobaRecord> getAllOsoby() {
        return osobaRepository.findAll();
    }

    public OsobaRecord createOsoba(String jmeno) {
        return osobaRepository.save(jmeno);
    }
}