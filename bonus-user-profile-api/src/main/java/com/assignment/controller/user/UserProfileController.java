package com.assignment.controller.user;

import com.assignment.model.user.ApiResponse;
import com.assignment.model.user.UserProfile;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/users")
public class UserProfileController {
    private List<UserProfile> userProfiles = new ArrayList<>();

    public UserProfileController() {
        userProfiles.add(new UserProfile(1L, "daniella_ineza", "daniella@example.com", "Daniella Ineza", 22, "Rwanda",
                "Full-stack developer", true));
        userProfiles
                .add(new UserProfile(2L, "john_doe", "john@example.com", "John Doe", 25, "USA", "Tech lover", true));
    }

    @GetMapping
    public ApiResponse<List<UserProfile>> getAllUsers() {
        return new ApiResponse<>(true, "User profiles retrieved successfully", userProfiles);
    }

    @GetMapping("/{userId}")
    public ResponseEntity<ApiResponse<UserProfile>> getUserById(@PathVariable Long userId) {
        return userProfiles.stream()
                .filter(u -> u.getUserId().equals(userId))
                .findFirst()
                .map(u -> ResponseEntity.ok(new ApiResponse<>(true, "User found", u)))
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(new ApiResponse<>(false, "User not found", null)));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<UserProfile>> createUser(@RequestBody UserProfile profile) {
        userProfiles.add(profile);
        return new ResponseEntity<>(new ApiResponse<>(true, "User profile created successfully", profile),
                HttpStatus.CREATED);
    }

    @PutMapping("/{userId}")
    public ResponseEntity<ApiResponse<UserProfile>> updateUser(@PathVariable Long userId,
            @RequestBody UserProfile details) {
        for (UserProfile u : userProfiles) {
            if (u.getUserId().equals(userId)) {
                u.setUsername(details.getUsername());
                u.setEmail(details.getEmail());
                u.setFullName(details.getFullName());
                u.setAge(details.getAge());
                u.setCountry(details.getCountry());
                u.setBio(details.getBio());
                u.setActive(details.isActive());
                return ResponseEntity.ok(new ApiResponse<>(true, "User profile updated successfully", u));
            }
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ApiResponse<>(false, "User not found", null));
    }

    @DeleteMapping("/{userId}")
    public ResponseEntity<ApiResponse<Void>> deleteUser(@PathVariable Long userId) {
        boolean removed = userProfiles.removeIf(u -> u.getUserId().equals(userId));
        if (removed) {
            return ResponseEntity.ok(new ApiResponse<>(true, "User profile deleted successfully", null));
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ApiResponse<>(false, "User not found", null));
    }

    @GetMapping("/search")
    public ApiResponse<List<UserProfile>> searchUsers(
            @RequestParam(required = false) String username,
            @RequestParam(required = false) String country,
            @RequestParam(required = false) Integer minAge,
            @RequestParam(required = false) Integer maxAge) {

        List<UserProfile> filtered = userProfiles.stream()
                .filter(u -> (username == null || u.getUsername().contains(username)))
                .filter(u -> (country == null || u.getCountry().equalsIgnoreCase(country)))
                .filter(u -> (minAge == null || u.getAge() >= minAge))
                .filter(u -> (maxAge == null || u.getAge() <= maxAge))
                .collect(Collectors.toList());

        return new ApiResponse<>(true, "Search completed", filtered);
    }

    @PatchMapping("/{userId}/status")
    public ResponseEntity<ApiResponse<UserProfile>> toggleStatus(@PathVariable Long userId,
            @RequestParam boolean active) {
        for (UserProfile u : userProfiles) {
            if (u.getUserId().equals(userId)) {
                u.setActive(active);
                String msg = active ? "User activated" : "User deactivated";
                return ResponseEntity.ok(new ApiResponse<>(true, msg, u));
            }
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ApiResponse<>(false, "User not found", null));
    }
}
