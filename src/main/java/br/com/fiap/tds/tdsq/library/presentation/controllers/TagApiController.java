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

import br.com.fiap.tds.tdsq.library.domainmodel.Tag;
import br.com.fiap.tds.tdsq.library.service.TagService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/tags")
public class TagApiController {

    private final TagService<Tag, UUID> tagService;

    @GetMapping
    public ResponseEntity<List<Tag>> findAll() {
        return ResponseEntity.ok(tagService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Tag> findById(@PathVariable("id") UUID id) {
        Tag tag = tagService.findById(id);
        if (tag == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(tag);
    }

    @PostMapping
    public ResponseEntity<Tag> save(@RequestBody Tag tag) {
        Tag newTag = tagService.create(tag);
        return new ResponseEntity<>(newTag, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Tag> update(@PathVariable("id") UUID id, @RequestBody Tag tag) {
        if (!tagService.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Tag not found");
        }

        tag.setId(id);
        return new ResponseEntity<>(this.tagService.create(tag), HttpStatus.CREATED);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Tag> partialUpdate(@PathVariable("id") UUID id, @RequestBody Tag tag) {
        try {
            Tag updateTag = tagService.partialUpdate(id, tag);
            return new ResponseEntity<>(updateTag, HttpStatus.CREATED);
        } catch (IllegalArgumentException e) {
            log.error(e.getMessage(), e);
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping
    public ResponseEntity<Void> deleteById(@RequestBody UUID id) {
        if (!tagService.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Tag not found");
        }

        tagService.removeById(id);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/removeObject")
    public ResponseEntity<Void> deleteByInstance(@RequestBody Tag tag) {
        if (!tagService.existsById(tag.getId())) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Tag not found");
        }

        tagService.removeByInstance(tag);
        return ResponseEntity.noContent().build();
    }

}
