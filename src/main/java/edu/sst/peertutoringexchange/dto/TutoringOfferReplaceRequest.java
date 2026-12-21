package edu.sst.peertutoringexchange.dto;

import jakarta.validation.constraints.*;
import java.util.List;

public record TutoringOfferReplaceRequest(
        @NotBlank @Size(max = 255) String title,
        @NotBlank String description,
        @NotNull List<@NotBlank @Size(max = 255) String> tags,
        @NotNull @Positive Long ownerId
) {}
