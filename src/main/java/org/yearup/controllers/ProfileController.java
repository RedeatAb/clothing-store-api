
// Defines the controller package
package org.yearup.controllers;
// Imports REST annotations
import org.springframework.web.bind.annotation.*;
// Imports the profile and user models
import org.yearup.models.Profile;
import org.yearup.models.User;
// Imports the required services
import org.yearup.service.ProfileService;
import org.yearup.service.UserService;

// Provides the authenticated user's identity
import java.security.Principal;

public class ProfileController {
    // Handles profile business logic
    private final ProfileService profileService;

    // Handles user lookups
    private final UserService userService;

    // Constructor dependency injection
    public ProfileController(ProfileService profileService,
                             UserService userService)
    {
        // Assigns the profile service
        this.profileService = profileService;

        // Assigns the user service
        this.userService = userService;
    }
}
