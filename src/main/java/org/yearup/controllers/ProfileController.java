
// Defines the controller package
package org.yearup.controllers;

// Enables authorization checks
import org.springframework.security.access.prepost.PreAuthorize;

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
@RestController // Makes this a REST controller
@RequestMapping("/profile") // Sets the base URL
@CrossOrigin // Allows cross-origin requests
@PreAuthorize("isAuthenticated()") // Requires login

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
    @GetMapping // Handles GET requests
    public Profile getProfile(Principal principal)
    {
        // Gets the logged-in username
        String userName = principal.getName();

        // Finds the user in the database
        User user = userService.getByUserName(userName);

        // Gets the user's ID
        int userId = user.getId();

        // Retrieves and returns the profile
        return profileService.getByUserId(userId);
    }
    @PutMapping // Handles PUT requests
    public Profile updateProfile(
            @RequestBody Profile profile, // Converts JSON to Profile
            Principal principal) // Identifies the logged-in user
    {
        // Gets the logged-in username
        String userName = principal.getName();

        // Finds the user in the database
        User user = userService.getByUserName(userName);

        // Gets the user's ID
        int userId = user.getId();

        // Updates and returns the profile
        return profileService.update(userId, profile);
    }
}
