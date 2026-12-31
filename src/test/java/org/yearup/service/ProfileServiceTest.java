package org.yearup.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

import org.yearup.models.Profile;
import org.yearup.repository.ProfileRepository;

import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProfileServiceTest
{
    // Mock the profile repository
    @Mock
    private ProfileRepository profileRepository;

    // Inject the mock into the profile service
    @InjectMocks
    private ProfileService profileService;
    @Test
    void getByUserId_shouldReturnCorrectProfile()
    {
        // ARRANGE

        // Create a sample user profile
        Profile profile = new Profile();
        profile.setUserId(1);
        profile.setFirstName("Jane");
        profile.setLastName("Doe");
        profile.setEmail("jane@example.com");

        // Simulate finding the user's profile
        when(profileRepository.findById(1))
                .thenReturn(Optional.of(profile));

        // ACT

        // Retrieve user 1's profile
        Profile result = profileService.getByUserId(1);

        // ASSERT

        // Verify the correct user ID
        assertEquals(1, result.getUserId());

        // Verify the profile information
        assertEquals("Jane", result.getFirstName());
        assertEquals("Doe", result.getLastName());
        assertEquals("jane@example.com", result.getEmail());

        // Verify the repository was called
        verify(profileRepository).findById(1);
    }
    @Test
    void create_shouldSaveNewProfile()
    {
        // ARRANGE

        // Create a new user profile
        Profile profile = new Profile();
        profile.setUserId(1);
        profile.setFirstName("Jane");
        profile.setLastName("Doe");
        profile.setEmail("jane@example.com");

        // Simulate saving the profile
        when(profileRepository.save(profile))
                .thenReturn(profile);

        // ACT

        // Create the profile
        Profile result = profileService.create(profile);

        // ASSERT

        // Verify the correct user ID
        assertEquals(1, result.getUserId());

        // Verify the profile information
        assertEquals("Jane", result.getFirstName());
        assertEquals("Doe", result.getLastName());
        assertEquals("jane@example.com", result.getEmail());

        // Verify the repository saved the profile
        verify(profileRepository).save(profile);
    }
}