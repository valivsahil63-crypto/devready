
package com.devready.backend.common;

import com.devready.backend.auth.UserRepository;
import com.devready.backend.auth.UserRepository.AccountSecurityStatus;

import org.springframework.dao.DataAccessException;
import org.springframework.security.oauth2.core.OAuth2Error;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.core.OAuth2TokenValidator;
import org.springframework.security.oauth2.core.OAuth2TokenValidatorResult;
import org.springframework.stereotype.Component;

@Component
public class AccountStatusJwtValidator implements OAuth2TokenValidator<Jwt> {

    private final UserRepository users;

    public AccountStatusJwtValidator(UserRepository users) {
        this.users = users;
    }

    @Override
    public OAuth2TokenValidatorResult validate(Jwt jwt) {

        String subject = jwt.getSubject();

        if (subject == null || subject.isBlank()) {
            return invalidToken("Invalid user identity.");
        }

        Long userId;

        try {
            userId = Long.parseLong(subject);

            if (userId <= 0) {
                return invalidToken("Invalid user identity.");
            }

        } catch (NumberFormatException e) {
            return invalidToken("Invalid user identity.");
        }

        try {
            AccountSecurityStatus account = users.findSecurityStatusById(userId)
                    .orElse(null);

            if (account == null || !account.getActive()) {
                return invalidToken("Account is inactive or no longer exists.");
            }

            String tokenRole = jwt.getClaimAsString("role");

            if (tokenRole == null || !tokenRole.equals(account.getRole())) {
                return invalidToken("User permissions have changed.");
            }

            return OAuth2TokenValidatorResult.success();

        } catch (DataAccessException e) {
            // Fail closed if account status cannot be verified.
            return invalidToken("Unable to verify account status.");
        }
    }

    private OAuth2TokenValidatorResult invalidToken(String message) {
        OAuth2Error error = new OAuth2Error(
                "invalid_token",
                message,
                null
        );

        return OAuth2TokenValidatorResult.failure(error);
    }
}
