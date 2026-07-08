package com.ifs.achadosperdidos.repository;

import com.ifs.achadosperdidos.model.AuthToken;
import java.util.Optional;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AuthTokenRepository extends JpaRepository<AuthToken, Long> {

    @EntityGraph(attributePaths = "usuario")
    Optional<AuthToken> findByToken(String token);
}
