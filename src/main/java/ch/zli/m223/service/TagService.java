package ch.zli.m223.service;

import java.util.List;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

import ch.zli.m223.model.Tag;
import ch.zli.m223.repository.TagRepository;

@ApplicationScoped
public class TagService {

    @Inject
    private TagRepository tagRepository;

    @Transactional
    public Tag createTag(Tag tag) {
        tagRepository.persist(tag);
        return tag;
    }

    public List<Tag> findAll() {
        return tagRepository.listAll();
    }

    public Tag findById(Long id) {
        return tagRepository.findById(id);
    }

    @Transactional
    public Tag updateTag(Long id, Tag updatedTag) {
        Tag tag = tagRepository.findById(id);

        if (tag == null) {
            return null;
        }

        tag.setTitle(updatedTag.getTitle());
        return tag;
    }

    @Transactional
    public boolean deleteTag(Long id) {
        return tagRepository.deleteById(id);
    }
}