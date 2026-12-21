package edu.sst.peertutoringexchange.repository;

import edu.sst.peertutoringexchange.entity.TutoringOffer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface TutoringOfferRepository extends JpaRepository<TutoringOffer, Long> {
    List<TutoringOffer> findByOwner_Id(Long ownerId);

    @Query("select distinct e from TutoringOffer e join e.tags t where lower(t) = lower(:tag)")
    List<TutoringOffer> findDistinctByTag(@Param("tag") String tag);
}
