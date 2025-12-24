package org.example.controller;

import lombok.RequiredArgsConstructor;
import org.example.dto.request.CourseReviewRequest;
import org.example.dto.response.CourseReviewResponse;
import org.example.entity.CourseReview;
import org.example.mapper.CourseReviewMapper;
import org.example.service.CourseReviewService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/course-reviews")
@RequiredArgsConstructor
public class CourseReviewController {
    private final CourseReviewService courseReviewService;
    private final CourseReviewMapper courseReviewMapper;

    @GetMapping
    public List<CourseReviewResponse> getAllCourseReviews() {
        return courseReviewService.getAllCourseReviews().stream()
                .map(courseReviewMapper::toResponse)
                .collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public CourseReviewResponse getCourseReviewById(@PathVariable Long id) {
        CourseReview courseReview = courseReviewService.getCourseReviewById(id);
        return courseReviewMapper.toResponse(courseReview);
    }

    @PostMapping
    public CourseReviewResponse createCourseReview(@RequestBody CourseReviewRequest courseReviewRequest) {
        CourseReview courseReview = courseReviewMapper.toEntity(courseReviewRequest);
        CourseReview createdCourseReview = courseReviewService.createCourseReview(courseReview);
        return courseReviewMapper.toResponse(createdCourseReview);
    }

    @PostMapping("/{courseId}/{studentId}")
    public CourseReviewResponse createCourseReview(
            @PathVariable Long courseId,
            @PathVariable Long studentId,
            @RequestBody CourseReviewRequest courseReviewRequest) {
        CourseReview courseReview = courseReviewMapper.toEntity(courseReviewRequest);
        CourseReview createdCourseReview = courseReviewService.createCourseReview(courseId, studentId, courseReview);
        return courseReviewMapper.toResponse(createdCourseReview);
    }

    @PutMapping("/{id}")
    public CourseReviewResponse updateCourseReview(@PathVariable Long id, @RequestBody CourseReviewRequest courseReviewRequest) {
        CourseReview updatedReview = courseReviewService.updateCourseReview(id, courseReviewRequest);
        return courseReviewMapper.toResponse(updatedReview);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCourseReview(@PathVariable Long id) {
        courseReviewService.deleteCourseReview(id);
        return ResponseEntity.noContent().build();
    }
}
