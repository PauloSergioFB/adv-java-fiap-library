package br.com.fiap.tds.tdsq.library.service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import br.com.fiap.tds.tdsq.library.domainmodel.Profile;
import br.com.fiap.tds.tdsq.library.domainmodel.repositories.ProfileRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProfileServiceImpl implements ProfileService<Profile, UUID> {

    private final ProfileRepository tagRepository;

    @Override
    public List<Profile> findAll() {
        return new ArrayList<>(tagRepository.findAll());
    }

    @Override
    public Profile findById(UUID id) {
        return tagRepository.findById(id).orElse(null);
    }

    @Override
    public boolean existsById(UUID id) {
        return tagRepository.existsById(id);
    }

    @Override
    public Profile create(Profile tag) {
        return tagRepository.save(tag);
    }

    @Override
    public Profile partialUpdate(UUID id, Profile tag) {
        if (tagRepository.existsById(id)) {
            throw new IllegalArgumentException("Entity not found");
        }

        Profile tagFromDatabase = tagRepository.findById(id).orElse(null);

        if (tagFromDatabase.getBio() != null && !tagFromDatabase.getBio().equals(tag.getBio()))
            tagFromDatabase.setBio(tag.getBio());

        if (tagFromDatabase.getProfilePicture() != null
                && !tagFromDatabase.getProfilePicture().equals(tag.getProfilePicture()))
            tagFromDatabase.setProfilePicture(tag.getProfilePicture());

        return create(tagFromDatabase);
    }

    @Override
    public void removeById(UUID id) {
        tagRepository.deleteById(id);
    }

    @Override
    public void removeByInstance(Profile tag) {
        removeById(tag.getId());
    }

}
