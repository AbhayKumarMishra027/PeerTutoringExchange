package edu.sst.peertutoringexchange.dto;

import com.fasterxml.jackson.annotation.JsonSetter;
import com.fasterxml.jackson.annotation.Nulls;
import jakarta.validation.constraints.*;
import java.util.List;

public class TutoringOfferPatchRequest {
    @JsonSetter(nulls = Nulls.FAIL)
    public @Pattern(regexp = "(?s).*\\S.*") @Size(max = 255) String title;

    @JsonSetter(nulls = Nulls.FAIL)
    public @Pattern(regexp = "(?s).*\\S.*") String description;

    @JsonSetter(nulls = Nulls.FAIL)
    public List<@NotBlank @Size(max = 255) String> tags;

    @JsonSetter(nulls = Nulls.FAIL)
    public @Positive Long ownerId;
}
