package com.example.demo.repositories;

import com.example.demo.jooq.tables.records.OsobaRecord;
import lombok.RequiredArgsConstructor;
import org.jooq.DSLContext;
import org.springframework.stereotype.Repository;

import java.util.List;

import static com.example.demo.jooq.tables.Osoba.OSOBA;

@Repository
@RequiredArgsConstructor
public class OsobaRepository {

    private final DSLContext dsl;

    public List<OsobaRecord> findAll() {
        return dsl.selectFrom(OSOBA).fetchInto(OsobaRecord.class);
    }

    public OsobaRecord save(String jmeno) {
        return dsl.insertInto(OSOBA)
                .set(OSOBA.JMENO, jmeno)
                .returning()
                .fetchOne();
    }
}