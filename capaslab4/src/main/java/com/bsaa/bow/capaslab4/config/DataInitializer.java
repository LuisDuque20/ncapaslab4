package com.bsaa.bow.capaslab4.config;


import com.bsaa.bow.capaslab4.entities.Specimen;
import com.bsaa.bow.capaslab4.repositories.SpecimenRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * Seeds the H2 in-memory database with sample Hyrule specimens at startup.
 * Remove or disable this class when connecting to a real persistent database.
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final SpecimenRepository specimenRepository;

    @Override
    public void run(String... args) {
        if (specimenRepository.count() > 0) return; // idempotent

        List<Specimen> specimens = List.of(
                Specimen.builder().name("Bokoblin").region("Necluda").dangerLevel(3).isFriendly(false).build(),
                Specimen.builder().name("Lizalfos").region("Lanayru").dangerLevel(5).isFriendly(false).build(),
                Specimen.builder().name("Korok").region("Korok Forest").dangerLevel(1).isFriendly(true).build(),
                Specimen.builder().name("Goron").region("Death Mountain").dangerLevel(2).isFriendly(true).build(),
                Specimen.builder().name("Lynel").region("Akkala").dangerLevel(10).isFriendly(false).build(),
                Specimen.builder().name("Rito").region("Tabantha").dangerLevel(1).isFriendly(true).build(),
                Specimen.builder().name("Hinox").region("Faron").dangerLevel(8).isFriendly(false).build(),
                Specimen.builder().name("Zora").region("Lanayru").dangerLevel(1).isFriendly(true).build(),
                Specimen.builder().name("Guardian").region("Hyrule Field").dangerLevel(9).isFriendly(false).build(),
                Specimen.builder().name("Moblin").region("Hebra").dangerLevel(4).isFriendly(false).build(),
                Specimen.builder().name("Molduga").region("Gerudo Desert").dangerLevel(7).isFriendly(false).build(),
                Specimen.builder().name("Cucco").region("Kakariko Village").dangerLevel(99).isFriendly(true).build()
        );

        specimenRepository.saveAll(specimens);
        log.info("✅ Sheikah Slate initialised — {} specimens registered.", specimens.size());
    }
}