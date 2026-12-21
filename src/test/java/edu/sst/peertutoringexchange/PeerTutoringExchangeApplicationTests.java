package edu.sst.peertutoringexchange;

import edu.sst.peertutoringexchange.dto.TutorProfileCreateRequest;
import edu.sst.peertutoringexchange.dto.TutoringOfferCreateRequest;
import edu.sst.peertutoringexchange.service.TutorProfileService;
import edu.sst.peertutoringexchange.service.TutoringOfferService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
@Transactional
class PeerTutoringExchangeApplicationTests {
    private final TutorProfileService profiles;
    private final TutoringOfferService offers;

    @Autowired
    PeerTutoringExchangeApplicationTests(TutorProfileService profiles, TutoringOfferService offers) {
        this.profiles = profiles;
        this.offers = offers;
    }

    @Test
    void findsOffersByOwnerAndExactTag() {
        String tag = UUID.randomUUID().toString();
        var profile = profiles.create(new TutorProfileCreateRequest(
                "Asha Rao", tag + "@example.test", "Java tutor", List.of("java")));
        var offer = offers.create(new TutoringOfferCreateRequest(
                "Collections", "Beginner exercises", List.of(tag, tag.toUpperCase()), profile.id()));

        assertEquals(List.of(offer), offers.findByOwnerId(profile.id()));
        assertEquals(List.of(offer), offers.searchByTag(tag));
        assertEquals(List.of(), offers.searchByTag(tag.substring(1)));
    }
}
