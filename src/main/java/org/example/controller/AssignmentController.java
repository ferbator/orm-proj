package org.example.controller;

import lombok.RequiredArgsConstructor;
import org.example.dto.request.AssignmentRequest;
import org.example.dto.response.AssignmentResponse;
import org.example.entity.Assignment;
import org.example.mapper.AssignmentMapper;
import org.example.service.AssignmentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/assignments")
@RequiredArgsConstructor
public class AssignmentController {
    private final AssignmentService assignmentService;
    private final AssignmentMapper assignmentMapper;

    @GetMapping
    public List<AssignmentResponse> getAllAssignments() {
        return assignmentService.getAllAssignments().stream()
                .map(assignmentMapper::toResponse)
                .collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public AssignmentResponse getAssignmentById(@PathVariable Long id) {
        Assignment assignment = assignmentService.getAssignmentById(id);
        return assignmentMapper.toResponse(assignment);
    }

    @PostMapping
    public AssignmentResponse createAssignment(@RequestBody AssignmentRequest assignmentRequest) {
        Assignment assignment = assignmentMapper.toEntity(assignmentRequest);
        Assignment createdAssignment = assignmentService.createAssignment(assignment);
        return assignmentMapper.toResponse(createdAssignment);
    }

    @PutMapping("/{id}")
    public AssignmentResponse updateAssignment(@PathVariable Long id, @RequestBody AssignmentRequest assignmentRequest) {
        Assignment updatedAssignment = assignmentService.updateAssignment(id, assignmentRequest);
        return assignmentMapper.toResponse(updatedAssignment);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAssignment(@PathVariable Long id) {
        assignmentService.deleteAssignment(id);
        return ResponseEntity.noContent().build();
    }

}
