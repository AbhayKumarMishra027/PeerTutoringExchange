package edu.sst.peertutoringexchange.service;

import edu.sst.peertutoringexchange.dto.*;
import edu.sst.peertutoringexchange.entity.TutoringOffer;
import edu.sst.peertutoringexchange.repository.TutoringOfferRepository;
import edu.sst.peertutoringexchange.entity.TutorProfile;
import edu.sst.peertutoringexchange.repository.TutorProfileRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class TutoringOfferService {
    private final TutoringOfferRepository repository;
    private final TutorProfileRepository profiles;

    public TutoringOfferService(TutoringOfferRepository repository, TutorProfileRepository profiles) {
        this.repository = repository;
        this.profiles = profiles;
    }

    @Transactional
    public TutoringOfferResponse create(TutoringOfferCreateRequest request) {
        TutoringOffer offer = new TutoringOffer();
        offer.setTitle(request.title());
        offer.setDescription(request.description());
        offer.setTags(request.tags());
        offer.setOwner(requireOwner(request.ownerId()));
        return response(repository.save(offer));
    }

    public List<TutoringOfferResponse> findAll() {
        return repository.findAll().stream().map(this::response).toList();
    }

    public TutoringOfferResponse findById(Long id) {
        return response(requireById(id));
    }

    @Transactional
    public TutoringOfferResponse replace(Long id, TutoringOfferReplaceRequest request) {
        TutoringOffer offer = requireById(id);
        offer.setTitle(request.title());
        offer.setDescription(request.description());
        offer.setTags(request.tags());
        offer.setOwner(requireOwner(request.ownerId()));
        return response(offer);
    }

    @Transactional
    public TutoringOfferResponse patch(Long id, TutoringOfferPatchRequest request) {
        TutoringOffer offer = requireById(id);
        if (request.title != null) {
            offer.setTitle(request.title);
        }
        if (request.description != null) {
            offer.setDescription(request.description);
        }
        if (request.tags != null) {
            offer.setTags(request.tags);
        }
        if (request.ownerId != null) {
            offer.setOwner(requireOwner(request.ownerId));
        }
        return response(offer);
    }

    public List<TutoringOfferResponse> searchByTag(String tag) {
        return repository.findDistinctByTag(tag).stream().map(this::response).toList();
    }

    public List<TutoringOfferResponse> findByOwnerId(Long ownerId) {
        requireOwner(ownerId);
        return repository.findByOwner_Id(ownerId).stream().map(this::response).toList();
    }

    private TutoringOffer requireById(Long id) {
        return repository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }

    private TutorProfile requireOwner(Long id) {
        return profiles.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }

    private TutoringOfferResponse response(TutoringOffer offer) {
        return new TutoringOfferResponse(
                offer.getId(),
                offer.getTitle(),
                offer.getDescription(),
                List.copyOf(offer.getTags()),
                offer.getOwner().getId());
    }
}
