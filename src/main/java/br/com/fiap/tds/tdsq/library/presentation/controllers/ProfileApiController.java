package br.com.fiap.tds.tdsq.library.presentation.controllers;

import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import br.com.fiap.tds.tdsq.library.domainmodel.Profile;
import br.com.fiap.tds.tdsq.library.service.ProfileService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/profiles")
public class ProfileApiController {

    private final ProfileService<Profile, UUID> profileService;

    @GetMapping
    public ResponseEntity<List<Profile>> findAll() {
        return ResponseEntity.ok(profileService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Profile> findById(@PathVariable("id") UUID id) {
        Profile profile = profileService.findById(id);
        if (profile == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(profile);
    }

    @PostMapping
    public ResponseEntity<Profile> save(@RequestBody Profile profile) {
        Profile newProfile = profileService.create(profile);
        return new ResponseEntity<>(newProfile, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Profile> update(@PathVariable("id") UUID id, @RequestBody Profile profile) {
        if (!profileService.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Profile not found");
        }

        profile.setId(id);
        return new ResponseEntity<>(this.profileService.create(profile), HttpStatus.CREATED);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Profile> partialUpdate(@PathVariable("id") UUID id, @RequestBody Profile profile) {
        try {
            Profile updateProfile = profileService.partialUpdate(id, profile);
            return new ResponseEntity<>(updateProfile, HttpStatus.CREATED);
        } catch (IllegalArgumentException e) {
            log.error(e.getMessage(), e);
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping
    public ResponseEntity<Void> deleteById(@RequestBody UUID id) {
        if (!profileService.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Profile not found");
        }

        profileService.removeById(id);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/removeObject")
    public ResponseEntity<Void> deleteByInstance(@RequestBody Profile profile) {
        if (!profileService.existsById(profile.getId())) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Profile not found");
        }

        profileService.removeByInstance(profile);
        return ResponseEntity.noContent().build();
    }

}
