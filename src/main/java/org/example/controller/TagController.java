package org.example.controller;

import lombok.RequiredArgsConstructor;
import org.example.dto.request.TagRequest;
import org.example.dto.response.TagResponse;
import org.example.entity.Tag;
import org.example.mapper.TagMapper;
import org.example.service.TagService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/tags")
@RequiredArgsConstructor
public class TagController {
    private final TagService tagService;
    private final TagMapper tagMapper;

    @GetMapping
    public List<TagResponse> getAllTags() {
        return tagService.getAllTags().stream()
                .map(tagMapper::toResponse)
                .collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public TagResponse getTagById(@PathVariable Long id) {
        Tag tag = tagService.getTagById(id);
        return tagMapper.toResponse(tag);
    }

    @PostMapping
    public TagResponse createTag(@RequestBody TagRequest tagRequest) {
        Tag tag = tagMapper.toEntity(tagRequest);
        Tag createdTag = tagService.createTag(tag);
        return tagMapper.toResponse(createdTag);
    }

    @PutMapping("/{id}")
    public TagResponse updateTag(@PathVariable Long id, @RequestBody TagRequest tagRequest) {
        Tag updatedTag = tagService.updateTag(id, tagRequest);
        return tagMapper.toResponse(updatedTag);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTag(@PathVariable Long id) {
        tagService.deleteTag(id);
        return ResponseEntity.noContent().build();
    }
}
