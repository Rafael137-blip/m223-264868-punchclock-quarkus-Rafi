
package ch.zli.m223.service;

import java.util.ArrayList;
import java.util.List;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.NotFoundException;

import ch.zli.m223.dto.EntryDTO;
import ch.zli.m223.dto.EntryDetailDto;
import ch.zli.m223.model.Entry;
import ch.zli.m223.model.Tag;
import ch.zli.m223.repository.EntryRepository;
import ch.zli.m223.repository.CategoryRepository;
import ch.zli.m223.repository.TagRepository;

@ApplicationScoped
public class EntryService {

    @Inject
    private EntryRepository entryRepository;

    @Inject
    private CategoryRepository categoryRepository;

    @Inject
    private TagRepository tagRepository;

    @Transactional
    public Entry createEntry(EntryDTO entryDTO) {
        Entry entry = new Entry();

        entry.setCheckIn(entryDTO.getCheckIn());
        entry.setCheckOut(entryDTO.getCheckOut());

        if (entryDTO.getCategoryId() != null) {
            var category = categoryRepository.findById(entryDTO.getCategoryId());

            if (category == null) {
                throw new NotFoundException("Kategorie nicht gefunden");
            }

            entry.setCategory(category);
        }

        List<Tag> tags = new ArrayList<>();

        if (entryDTO.getTagIds() != null) {
            for (Long tagId : entryDTO.getTagIds()) {
                Tag tag = tagRepository.findById(tagId);

                if (tag == null) {
                    throw new NotFoundException("Tag nicht gefunden: " + tagId);
                }

                tags.add(tag);
            }
        }

        entry.setTags(tags);
        entryRepository.persist(entry);

        return entry;
    }

    @Transactional
    public Entry updateEntry(Long id, EntryDTO entryDTO) {
        Entry entry = entryRepository.findById(id);

        if (entry == null) {
            throw new NotFoundException("Eintrag nicht gefunden");
        }

        entry.setCheckIn(entryDTO.getCheckIn());
        entry.setCheckOut(entryDTO.getCheckOut());

        if (entryDTO.getCategoryId() == null) {
            entry.setCategory(null);
        } else {
            var category = categoryRepository.findById(entryDTO.getCategoryId());

            if (category == null) {
                throw new NotFoundException("Kategorie nicht gefunden");
            }

            entry.setCategory(category);
        }

        List<Tag> tags = new ArrayList<>();

        if (entryDTO.getTagIds() != null) {
            for (Long tagId : entryDTO.getTagIds()) {
                Tag tag = tagRepository.findById(tagId);

                if (tag == null) {
                    throw new NotFoundException("Tag nicht gefunden: " + tagId);
                }

                tags.add(tag);
            }
        }

        entry.setTags(tags);

        return entry;
    }

    @Transactional
    public List<EntryDTO> findAll() {
        List<EntryDTO> result = new ArrayList<>();

        for (Entry entry : entryRepository.listAll()) {
            EntryDTO dto = new EntryDTO();

            dto.setId(entry.getId());
            dto.setCheckIn(entry.getCheckIn());
            dto.setCheckOut(entry.getCheckOut());

            if (entry.getCategory() != null) {
                dto.setCategoryId(entry.getCategory().getId());
            }

            List<Long> tagIds = new ArrayList<>();

            for (Tag tag : entry.getTags()) {
                tagIds.add(tag.getId());
            }

            dto.setTagIds(tagIds);
            result.add(dto);
        }

        return result;
    }

    private EntryDetailDto toEntryDetailDto(Entry entry) {
        EntryDetailDto dto = new EntryDetailDto();

        dto.setId(entry.getId());
        dto.setCheckIn(entry.getCheckIn());
        dto.setCheckOut(entry.getCheckOut());

        if (entry.getCategory() != null) {
            EntryDetailDto.CategoryDto categoryDto =
                    new EntryDetailDto.CategoryDto();

            categoryDto.setId(entry.getCategory().getId());
            categoryDto.setTitle(entry.getCategory().getTitle());

            dto.setCategory(categoryDto);
        }

        List<EntryDetailDto.TagDto> tagDtos = new ArrayList<>();

        for (Tag tag : entry.getTags()) {
            EntryDetailDto.TagDto tagDto =
                    new EntryDetailDto.TagDto();

            tagDto.setId(tag.getId());
            tagDto.setTitle(tag.getTitle());

            tagDtos.add(tagDto);
        }

        dto.setTags(tagDtos);

        return dto;
    }

    @Transactional
    public List<EntryDetailDto> findAllDetails() {
        List<EntryDetailDto> result = new ArrayList<>();

        for (Entry entry : entryRepository.listAll()) {
            result.add(toEntryDetailDto(entry));
        }

        return result;
    }

    @Transactional
    public EntryDetailDto findDetailById(Long id) {
        Entry entry = entryRepository.findById(id);

        if (entry == null) {
            return null;
        }

        return toEntryDetailDto(entry);
    }
}
