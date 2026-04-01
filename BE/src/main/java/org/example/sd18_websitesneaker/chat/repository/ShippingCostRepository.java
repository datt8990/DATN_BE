package org.example.sd18_websitesneaker.chat.repository;

import org.example.sd18_websitesneaker.chat.model.ShippingCostRecord;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

@Repository
public interface ShippingCostRepository extends MongoRepository<ShippingCostRecord, String> {

    Optional<ShippingCostRecord> findByMaHoaDon(String maHoaDon);

    List<ShippingCostRecord> findByCreatedAtBetween(Instant from, Instant to);

    List<ShippingCostRecord> findByFreeShipTrue();
}
