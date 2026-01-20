package com.gipit.bookshop_backend.repositories;

import com.gipit.bookshop_backend.models.ProccedCheckOut;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ProccedCheckoutRepository extends JpaRepository<ProccedCheckOut, Integer> {
    Optional<ProccedCheckOut> findByProccedCheckOutID(int id);
}
