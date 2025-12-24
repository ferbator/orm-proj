package org.example.service;

import lombok.RequiredArgsConstructor;
import org.example.entity.Profile;
import org.example.entity.User;
import org.example.exception.DuplicateEntityException;
import org.example.exception.EntityNotFoundException;
import org.example.repository.ProfileRepository;
import org.example.repository.UserRepository;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProfileService {
    private final ProfileRepository profileRepository;
    private final UserRepository userRepository;

    public Profile getProfileById(Long id) {
        return profileRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Profile with id " + id + " not found"));
    }

    public Profile createProfile(Profile profile) {
        Long userId = profile.getUser().getId();

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new EntityNotFoundException("User with id " + userId + " not found"));

        profile.setUser(user);

        try {
            return profileRepository.save(profile);
        } catch (DataIntegrityViolationException ex) {
            throw new DuplicateEntityException("Profile for this user already exists.");
        }
    }

    public Profile updateProfile(Long id, Profile profileDetails) {
        Profile profile = getProfileById(id);
        profile.setBio(profileDetails.getBio());
        profile.setAvatarUrl(profileDetails.getAvatarUrl());
        profile.setContactInfo(profileDetails.getContactInfo());
        return profileRepository.save(profile);
    }
}
