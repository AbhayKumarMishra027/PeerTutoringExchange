package edu.sst.peertutoringexchange.service;

import edu.sst.peertutoringexchange.dto.*;
import edu.sst.peertutoringexchange.entity.TutorProfile;
import edu.sst.peertutoringexchange.repository.TutorProfileRepository;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Locale;

@Service
@Transactional(readOnly = true)
public class TutorProfileService {
    private final TutorProfileRepository repository;

    public TutorProfileService(TutorProfileRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public TutorProfileResponse create(TutorProfileCreateRequest request) {
        TutorProfile profile = new TutorProfile();
        profile.setName(request.name());
        profile.setEmail(uniqueEmail(request.email(), profile.getId()));
        profile.setBio(request.bio());
        profile.setTags(request.tags());
        return save(profile);
    }

    public List<TutorProfileResponse> findAll() {
        return repository.findAll().stream().map(this::response).toList();
    }

    public TutorProfileResponse findById(Long id) {
        return response(requireById(id));
    }

    @Transactional
    public TutorProfileResponse replace(Long id, TutorProfileReplaceRequest request) {
        TutorProfile profile = requireById(id);
        profile.setName(request.name());
        profile.setEmail(uniqueEmail(request.email(), profile.getId()));
        profile.setBio(request.bio());
        profile.setTags(request.tags());
        return save(profile);
    }

    @Transactional
    public TutorProfileResponse patch(Long id, TutorProfilePatchRequest request) {
        TutorProfile profile = requireById(id);
        if (request.name != null) {
            profile.setName(request.name);
        }
        if (request.email != null) {
            profile.setEmail(uniqueEmail(request.email, profile.getId()));
        }
        if (request.bio != null) {
            profile.setBio(request.bio);
        }
        if (request.tags != null) {
            profile.setTags(request.tags);
        }
        return save(profile);
    }

    public List<TutorProfileResponse> searchByTag(String tag) {
        return repository.findDistinctByTag(tag).stream().map(this::response).toList();
    }

    private TutorProfile requireById(Long id) {
        return repository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }

    private String uniqueEmail(String email, Long id) {
        String normalized = email.toLowerCase(Locale.ROOT);
        if (repository.findByEmailIgnoreCase(normalized).filter(other -> !other.getId().equals(id)).isPresent()) {
            throw new ResponseStatusException(HttpStatus.CONFLICT);
        }
        return normalized;
    }

    private TutorProfileResponse save(TutorProfile profile) {
        try {
            return response(repository.saveAndFlush(profile));
        } catch (DataIntegrityViolationException ex) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Email already in use", ex);
        }
    }

    private TutorProfileResponse response(TutorProfile profile) {
        return new TutorProfileResponse(
                profile.getId(),
                profile.getName(),
                profile.getEmail(),
                profile.getBio(),
                List.copyOf(profile.getTags()));
    }
}
