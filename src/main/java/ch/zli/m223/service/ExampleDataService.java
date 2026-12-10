
package ch.zli.m223.service;

import ch.zli.m223.model.Category;
import ch.zli.m223.model.Tag;
import ch.zli.m223.model.Entry;
import ch.zli.m223.repository.CategoryRepository;
import ch.zli.m223.repository.TagRepository;
import ch.zli.m223.repository.EntryRepository;

import io.quarkus.runtime.StartupEvent;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.event.Observes;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

import org.eclipse.microprofile.config.inject.ConfigProperty;

import java.time.LocalDateTime;
import java.util.List;

@ApplicationScoped
public class ExampleDataService {

    @Inject
    CategoryRepository categoryRepository;

    @Inject
    TagRepository tagRepository;

    @Inject
    EntryRepository entryRepository;

    @ConfigProperty(
        name = "punchclock.example-data.enabled",
        defaultValue = "false"
    )
    boolean exampleDataEnabled;

    @Transactional
    void onStart(@Observes StartupEvent event) {
        if (exampleDataEnabled) {
            createExampleData();
        }
    }

    @Transactional
    void createExampleData() {

        // Prüfen, ob bereits Daten vorhanden sind
        if (categoryRepository.count() > 0 ||
            tagRepository.count() > 0 ||
            entryRepository.count() > 0) {

            System.out.println("Testdaten sind bereits vorhanden.");
            return;
        }

        // Kategorien erstellen
        Category arbeit = new Category();
        arbeit.setTitle("Arbeit");

        Category schule = new Category();
        schule.setTitle("Schule");

        Category freizeit = new Category();
        freizeit.setTitle("Freizeit");

        categoryRepository.persist(arbeit);
        categoryRepository.persist(schule);
        categoryRepository.persist(freizeit);

        // Tags erstellen
        Tag projekt = new Tag();
        projekt.setTitle("Projekt");

        Tag besprechung = new Tag();
        besprechung.setTitle("Besprechung");

        Tag lernen = new Tag();
        lernen.setTitle("Lernen");

        Tag pause = new Tag();
        pause.setTitle("Pause");

        tagRepository.persist(projekt);
        tagRepository.persist(besprechung);
        tagRepository.persist(lernen);
        tagRepository.persist(pause);

        // Zeitbuchungen erstellen
        Entry entry1 = new Entry();
        entry1.setCheckIn(LocalDateTime.of(2026, 12, 8, 8, 0));
        entry1.setCheckOut(LocalDateTime.of(2026, 12, 8, 12, 0));
        entry1.setCategory(arbeit);
        entry1.setTags(List.of(projekt, besprechung));

        Entry entry2 = new Entry();
        entry2.setCheckIn(LocalDateTime.of(2026, 12, 8, 13, 0));
        entry2.setCheckOut(LocalDateTime.of(2026, 12, 8, 17, 0));
        entry2.setCategory(arbeit);
        entry2.setTags(List.of(projekt));

        Entry entry3 = new Entry();
        entry3.setCheckIn(LocalDateTime.of(2026, 12, 9, 8, 0));
        entry3.setCheckOut(LocalDateTime.of(2026, 12, 9, 10, 0));
        entry3.setCategory(schule);
        entry3.setTags(List.of(lernen));

        Entry entry4 = new Entry();
        entry4.setCheckIn(LocalDateTime.of(2026, 12, 9, 10, 30));
        entry4.setCheckOut(LocalDateTime.of(2026, 12, 9, 12, 0));
        entry4.setCategory(schule);
        entry4.setTags(List.of(lernen, pause));

        Entry entry5 = new Entry();
        entry5.setCheckIn(LocalDateTime.of(2026, 12, 10, 14, 0));
        entry5.setCheckOut(LocalDateTime.of(2026, 12, 10, 16, 0));
        entry5.setCategory(freizeit);
        entry5.setTags(List.of(pause));

        entryRepository.persist(entry1);
        entryRepository.persist(entry2);
        entryRepository.persist(entry3);
        entryRepository.persist(entry4);
        entryRepository.persist(entry5);

        System.out.println("Testdaten wurden erfolgreich erstellt.");
    }
}
