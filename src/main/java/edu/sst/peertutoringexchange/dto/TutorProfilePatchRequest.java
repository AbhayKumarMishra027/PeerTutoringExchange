package edu.sst.peertutoringexchange.dto;

import com.fasterxml.jackson.annotation.JsonSetter;
import com.fasterxml.jackson.annotation.Nulls;
import jakarta.validation.constraints.*;
import java.util.List;

public class TutorProfilePatchRequest {
    @JsonSetter(nulls = Nulls.FAIL)
    public @Pattern(regexp = "(?s).*\\S.*") @Size(max = 255) String name;

    @JsonSetter(nulls = Nulls.FAIL)
    public @Pattern(regexp = "(?s).*\\S.*") @Size(max = 255) @Email String email;

    @JsonSetter(nulls = Nulls.FAIL)
    public @Pattern(regexp = "(?s).*\\S.*") String bio;

    @JsonSetter(nulls = Nulls.FAIL)
    public List<@NotBlank @Size(max = 255) String> tags;
}
