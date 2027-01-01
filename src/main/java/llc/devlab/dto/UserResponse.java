package llc.devlab.dto;

import llc.devlab.domain.enums.Role;
import llc.devlab.domain.enums.UserStatus;

import java.time.Instant;
import java.util.UUID;

public record UserResponse(UUID id, String name, String email, Role role, UserStatus userStatus, Instant createdAt) {
}
