package org.example.controller;

import lombok.RequiredArgsConstructor;
import org.example.dto.request.ProfileRequest;
import org.example.dto.response.ProfileResponse;
import org.example.entity.Profile;
import org.example.mapper.ProfileMapper;
import org.example.service.ProfileService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/profiles")
@RequiredArgsConstructor
public class ProfileController {
    private final ProfileService profileService;
    private final ProfileMapper profileMapper;

    @GetMapping("/{id}")
    public ProfileResponse getProfileById(@PathVariable Long id) {
        Profile profile = profileService.getProfileById(id);
        return profileMapper.toResponse(profile);
    }

    @PostMapping
    public ProfileResponse createProfile(@RequestBody ProfileRequest profileRequest) {
        Profile profile = profileMapper.toEntity(profileRequest);
        Profile createdProfile = profileService.createProfile(profile);
        return profileMapper.toResponse(createdProfile);
    }

    @PutMapping("/{id}")
    public ProfileResponse updateProfile(@PathVariable Long id, @RequestBody ProfileRequest profileRequest) {
        Profile profile = profileMapper.toEntity(profileRequest);
        Profile updatedProfile = profileService.updateProfile(id, profile);
        return profileMapper.toResponse(updatedProfile);
    }
}
