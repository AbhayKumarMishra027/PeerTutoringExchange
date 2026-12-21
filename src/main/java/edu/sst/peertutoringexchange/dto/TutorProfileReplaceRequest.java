package edu.sst.peertutoringexchange.dto;

import jakarta.validation.constraints.*;
import java.util.List;

public record TutorProfileReplaceRequest(
        @NotBlank @Size(max = 255) String name,
        @NotBlank @Size(max = 255) @Email String email,
        @NotBlank String bio,
        @NotNull List<@NotBlank @Size(max = 255) String> tags
) {}
