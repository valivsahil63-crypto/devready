
package com.devready.backend.auth;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByEmail(String email);

    boolean existsByEmail(String email);

    @Query("""
            SELECT u.active AS active, u.role AS role
            FROM User u
            WHERE u.id = :id
            """)
    Optional<AccountSecurityStatus> findSecurityStatusById(@Param("id") Long id);

    interface AccountSecurityStatus {
        boolean getActive();
        String getRole();
    }
}
