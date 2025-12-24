package org.example.controller;

import lombok.RequiredArgsConstructor;
import org.example.dto.request.LessonRequest;
import org.example.dto.response.LessonResponse;
import org.example.entity.Lesson;
import org.example.mapper.LessonMapper;
import org.example.service.LessonService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/lessons")
@RequiredArgsConstructor
public class LessonController {
    private final LessonService lessonService;
    private final LessonMapper lessonMapper;

    @GetMapping
    public List<LessonResponse> getAllLessons() {
        return lessonService.getAllLessons().stream()
                .map(lessonMapper::toResponse)
                .collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public LessonResponse getLessonById(@PathVariable Long id) {
        Lesson lesson = lessonService.getLessonById(id);
        return lessonMapper.toResponse(lesson);
    }

    @PostMapping
    public LessonResponse createLesson(@RequestBody LessonRequest lessonRequest) {
        Lesson lesson = lessonMapper.toEntity(lessonRequest);
        Lesson createdLesson = lessonService.createLesson(lesson);
        return lessonMapper.toResponse(createdLesson);
    }

    @PutMapping("/{id}")
    public LessonResponse updateLesson(@PathVariable Long id, @RequestBody LessonRequest lessonRequest) {
        Lesson updatedLesson = lessonService.updateLesson(id, lessonRequest);
        return lessonMapper.toResponse(updatedLesson);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteLesson(@PathVariable Long id) {
        lessonService.deleteLesson(id);
        return ResponseEntity.noContent().build();
    }
}
