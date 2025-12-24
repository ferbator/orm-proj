package org.example.service;

import lombok.RequiredArgsConstructor;
import org.example.dto.request.TagRequest;
import org.example.entity.Tag;
import org.example.exception.DuplicateEntityException;
import org.example.exception.EntityNotFoundException;
import org.example.repository.TagRepository;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TagService {
    private final TagRepository tagRepository;

    public List<Tag> getAllTags() {
        return tagRepository.findAll();
    }

    public Tag getTagById(Long id) {
        return tagRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Tag with id " + id + " not found"));
    }

    public Tag createTag(Tag tag) {
        try {
            return tagRepository.save(tag);
        } catch (DataIntegrityViolationException ex) {
            throw new DuplicateEntityException("Tag with this name already exists.");
        }
    }

    public Tag updateTag(Long id, TagRequest tagRequest) {
        Tag existingTag = tagRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Tag with id " + id + " not found"));

        if (tagRequest.getName() != null) {
            existingTag.setName(tagRequest.getName());
        }

        return tagRepository.save(existingTag);
    }

    public void deleteTag(Long id) {
        Tag tag = tagRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Tag with id " + id + " not found"));
        tagRepository.delete(tag);
    }
}
