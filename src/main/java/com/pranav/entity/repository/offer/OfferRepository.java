package com.pranav.entity.repository.offer;
import com.pranav.entity.offers.Offer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OfferRepository extends JpaRepository<Offer, Long> {
}