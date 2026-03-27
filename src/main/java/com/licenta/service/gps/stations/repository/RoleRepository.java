package com.licenta.service.gps.stations.repository;

import com.licenta.service.gps.stations.domain.bo.ERole;
import com.licenta.service.gps.stations.domain.bo.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RoleRepository extends JpaRepository<Role, Long> {
    Optional<Role> findByName(ERole name);
}