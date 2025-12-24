package org.example.controller;

import lombok.RequiredArgsConstructor;
import org.example.dto.request.SubmissionContentRequest;
import org.example.dto.request.SubmissionRequest;
import org.example.dto.response.SubmissionResponse;
import org.example.entity.Submission;
import org.example.mapper.SubmissionMapper;
import org.example.service.SubmissionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/submissions")
@RequiredArgsConstructor
public class SubmissionController {
    private final SubmissionService submissionService;
    private final SubmissionMapper submissionMapper;

    @GetMapping
    public List<SubmissionResponse> getAllSubmissions() {
        return submissionService.getAllSubmissions().stream()
                .map(submissionMapper::toResponse)
                .collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public SubmissionResponse getSubmissionById(@PathVariable Long id) {
        Submission submission = submissionService.getSubmissionById(id);
        return submissionMapper.toResponse(submission);
    }

    @PostMapping
    public SubmissionResponse createSubmission(@RequestBody SubmissionRequest submissionRequest) {
        Submission submission = submissionMapper.toEntity(submissionRequest);
        Submission createdSubmission = submissionService.createSubmission(submission);
        return submissionMapper.toResponse(createdSubmission);
    }

    @PostMapping("/submit")
    public SubmissionResponse submitAssignment(
            @RequestParam Long assignmentId,
            @RequestParam Long studentId,
            @RequestBody SubmissionContentRequest contentRequest) {
        Submission submission = submissionService.submitAssignment(assignmentId, studentId, contentRequest.getContent());
        return submissionMapper.toResponse(submission);
    }

    @GetMapping("/assignment/{assignmentId}")
    public List<SubmissionResponse> getSubmissionsByAssignmentId(@PathVariable Long assignmentId) {
        List<Submission> submissions = submissionService.getSubmissionsByAssignmentId(assignmentId);
        return submissions.stream()
                .map(submissionMapper::toResponse)
                .collect(Collectors.toList());
    }

    @GetMapping("/student/{studentId}")
    public List<SubmissionResponse> getSubmissionsByStudentId(@PathVariable Long studentId) {
        List<Submission> submissions = submissionService.getSubmissionsByStudentId(studentId);
        return submissions.stream()
                .map(submissionMapper::toResponse)
                .collect(Collectors.toList());
    }

    @PutMapping("/{id}")
    public SubmissionResponse updateSubmission(@PathVariable Long id, @RequestBody SubmissionRequest submissionRequest) {
        Submission updatedSubmission = submissionService.updateSubmission(id, submissionRequest);
        return submissionMapper.toResponse(updatedSubmission);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSubmission(@PathVariable Long id) {
        submissionService.deleteSubmission(id);
        return ResponseEntity.noContent().build();
    }
}
