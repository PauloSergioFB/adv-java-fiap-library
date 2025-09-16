package br.com.fiap.tds.tdsq.library.service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import br.com.fiap.tds.tdsq.library.domainmodel.Tag;
import br.com.fiap.tds.tdsq.library.domainmodel.repositories.TagRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TagServiceImpl implements TagService<Tag, UUID> {

    private final TagRepository tagRepository;

    @Override
    public List<Tag> findAll() {
        return new ArrayList<>(tagRepository.findAll());
    }

    @Override
    public Tag findById(UUID id) {
        return tagRepository.findById(id).orElse(null);
    }

    @Override
    public boolean existsById(UUID id) {
        return tagRepository.existsById(id);
    }

    @Override
    public Tag create(Tag tag) {
        return tagRepository.save(tag);
    }

    @Override
    public Tag partialUpdate(UUID id, Tag tag) {
        if (tagRepository.existsById(id)) {
            throw new IllegalArgumentException("Entity not found");
        }

        Tag tagFromDatabase = tagRepository.findById(id).orElse(null);

        if (tagFromDatabase.getName() != null && !tagFromDatabase.getName().equals(tag.getName()))
            tagFromDatabase.setName(tag.getName());

        return create(tagFromDatabase);
    }

    @Override
    public void removeById(UUID id) {
        tagRepository.deleteById(id);
    }

    @Override
    public void removeByInstance(Tag tag) {
        removeById(tag.getId());
    }

}
