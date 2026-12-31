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
    @Test
    void update_shouldUpdateExistingProfile()
    {
        // ARRANGE

        // Create the existing profile
        Profile existing = new Profile();
        existing.setUserId(1);
        existing.setFirstName("Jane");
        existing.setLastName("Doe");

        // Create the updated profile
        Profile updated = new Profile();
        updated.setUserId(99);
        updated.setFirstName("Sarah");
        updated.setLastName("Smith");
        updated.setPhone("2145551234");
        updated.setEmail("sarah@example.com");
        updated.setAddress("123 Main Street");
        updated.setCity("Dallas");
        updated.setState("TX");
        updated.setZip("75201");

        // Simulate finding the existing profile
        when(profileRepository.findById(1))
                .thenReturn(Optional.of(existing));

        // Simulate saving the updated profile
        when(profileRepository.save(existing))
                .thenReturn(existing);

        // ACT

        // Update user 1's profile
        Profile result = profileService.update(1, updated);

        // ASSERT

        // Verify all eight fields were updated
        assertEquals("Sarah", result.getFirstName());
        assertEquals("Smith", result.getLastName());
        assertEquals("2145551234", result.getPhone());
        assertEquals("sarah@example.com", result.getEmail());
        assertEquals("123 Main Street", result.getAddress());
        assertEquals("Dallas", result.getCity());
        assertEquals("TX", result.getState());
        assertEquals("75201", result.getZip());

        // Verify the original user ID is preserved
        assertEquals(1, result.getUserId());

        // Verify the repository saved the changes
        verify(profileRepository).save(existing);
    }
    @Test
    void getByUserId_shouldThrowExceptionWhenProfileNotFound()
    {
        // ARRANGE

        // Simulate a nonexistent profile
        when(profileRepository.findById(999))
                .thenReturn(Optional.empty());

        // ACT

        // Capture the expected exception
        ResponseStatusException exception = assertThrows(
                ResponseStatusException.class,
                () -> profileService.getByUserId(999)
        );

        // ASSERT

        // Verify the status code is 404
        assertEquals(HttpStatus.NOT_FOUND, exception.getStatusCode());

        // Verify the exception message
        assertEquals("Profile not found", exception.getReason());

        // Verify the repository was called
        verify(profileRepository).findById(999);
    }
}