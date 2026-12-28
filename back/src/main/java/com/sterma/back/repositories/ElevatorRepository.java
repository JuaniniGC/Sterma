package com.sterma.back.repositories;

import com.sterma.back.models.Elevator;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ElevatorRepository extends
        JpaRepository<Elevator, Long>,
        JpaSpecificationExecutor<Elevator> {

    List<Elevator> findByCommunityId(Long communityId);

    boolean existsByRae(String rae);

    Optional<Elevator> findByRae(String rae);
}
