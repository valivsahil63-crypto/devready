
package com.devready.backend.common;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import com.devready.backend.auth.UserRepository;
import com.devready.backend.auth.UserRepository.AccountSecurityStatus;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.dao.DataAccessResourceFailureException;
import org.springframework.security.oauth2.core.OAuth2TokenValidatorResult;
import org.springframework.security.oauth2.jwt.Jwt;

class AccountStatusJwtValidatorTest {

    private UserRepository users;
    private AccountStatusJwtValidator validator;
    private AccountSecurityStatus account;

    @BeforeEach
    void setUp() {
        users = mock(UserRepository.class);
        validator = new AccountStatusJwtValidator(users);
        account = mock(AccountSecurityStatus.class);
    }

    private Jwt createToken(String subject, String role) {
        return Jwt.withTokenValue("test-token")
                .header("alg", "HS256")
                .subject(subject)
                .claim("role", role)
                .build();
    }

    @Test
    void acceptsTokenForActiveUserWithMatchingRole() {
        when(users.findSecurityStatusById(42L)).thenReturn(Optional.of(account));
        when(account.getActive()).thenReturn(true);
        when(account.getRole()).thenReturn("STUDENT");

        OAuth2TokenValidatorResult result =
                validator.validate(createToken("42", "STUDENT"));

        assertThat(result.hasErrors()).isFalse();
    }

    @Test
    void rejectsTokenForDeactivatedUser() {
        when(users.findSecurityStatusById(42L)).thenReturn(Optional.of(account));
        when(account.getActive()).thenReturn(false);

        OAuth2TokenValidatorResult result =
                validator.validate(createToken("42", "STUDENT"));

        assertThat(result.hasErrors()).isTrue();
    }

    @Test
    void rejectsTokenForDeletedUser() {
        when(users.findSecurityStatusById(42L)).thenReturn(Optional.empty());

        OAuth2TokenValidatorResult result =
                validator.validate(createToken("42", "STUDENT"));

        assertThat(result.hasErrors()).isTrue();
    }

    @Test
    void rejectsTokenWhenUserRoleHasChanged() {
        when(users.findSecurityStatusById(42L)).thenReturn(Optional.of(account));
        when(account.getActive()).thenReturn(true);
        when(account.getRole()).thenReturn("ADMIN");

        OAuth2TokenValidatorResult result =
                validator.validate(createToken("42", "STUDENT"));

        assertThat(result.hasErrors()).isTrue();
    }

    @Test
    void rejectsTokenWhenDatabaseVerificationFails() {
        when(users.findSecurityStatusById(42L))
                .thenThrow(new DataAccessResourceFailureException("Database unavailable"));

        OAuth2TokenValidatorResult result =
                validator.validate(createToken("42", "STUDENT"));

        assertThat(result.hasErrors()).isTrue();
    }

    @Test
    void rejectsInvalidUserIdentity() {
        OAuth2TokenValidatorResult result =
                validator.validate(createToken("invalid-id", "STUDENT"));

        assertThat(result.hasErrors()).isTrue();
    }
}
