package org.example.controller;

import lombok.RequiredArgsConstructor;
import org.example.dto.request.ModuleRequest;
import org.example.dto.response.ModuleResponse;
import org.example.entity.Module;
import org.example.mapper.ModuleMapper;
import org.example.service.ModuleService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/modules")
@RequiredArgsConstructor
public class ModuleController {
    private final ModuleService moduleService;
    private final ModuleMapper moduleMapper;

    @GetMapping
    public List<ModuleResponse> getAllModules() {
        return moduleService.getAllModules().stream()
                .map(moduleMapper::toResponse)
                .collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public ModuleResponse getModuleById(@PathVariable Long id) {
        Module module = moduleService.getModuleById(id);
        return moduleMapper.toResponse(module);
    }

    @PostMapping
    public ModuleResponse createModule(@RequestBody ModuleRequest moduleRequest) {
        Module module = moduleMapper.toEntity(moduleRequest);
        Module createdModule = moduleService.createModule(module);
        return moduleMapper.toResponse(createdModule);
    }

    @PutMapping("/{id}")
    public ModuleResponse updateModule(@PathVariable Long id, @RequestBody ModuleRequest moduleRequest) {
        Module updatedModule = moduleService.updateModule(id, moduleRequest);
        return moduleMapper.toResponse(updatedModule);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteModule(@PathVariable Long id) {
        moduleService.deleteModule(id);
        return ResponseEntity.noContent().build();
    }
}
