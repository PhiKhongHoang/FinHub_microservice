package com.finhub.auth_service.configuration;

import com.nimbusds.jose.crypto.MACVerifier;
import com.nimbusds.jwt.SignedJWT;
import lombok.experimental.NonFinal;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.security.oauth2.jwt.JwtException;
import org.springframework.stereotype.Component;

import java.text.ParseException;
import java.time.Instant;


@Component
public class CustomJwtDecoder implements JwtDecoder {

    private final MACVerifier verifier;

    public CustomJwtDecoder(@Value("${jwt.signerKey}") String signerKey) throws Exception {
        this.verifier = new MACVerifier(signerKey);
    }

    @Override
    public Jwt decode(String token) throws JwtException {
        try {
            SignedJWT signedJWT = SignedJWT.parse(token);

            // 1. Verify signature
            if (!signedJWT.verify(verifier)) {
                throw new JwtException("Invalid JWT signature");
            }

            // 2. Check expiration
            var exp = signedJWT.getJWTClaimsSet().getExpirationTime();
            if (exp == null || exp.toInstant().isBefore(Instant.now())) {
                throw new JwtException("JWT expired");
            }

            // 3. Build Spring Security Jwt
            return new Jwt(token,
                    signedJWT.getJWTClaimsSet().getIssueTime().toInstant(),
                    exp.toInstant(),
                    signedJWT.getHeader().toJSONObject(),
                    signedJWT.getJWTClaimsSet().getClaims()
            );

        } catch (Exception e) {
            throw new JwtException("Invalid token: " + e.getMessage());
        }
    }
}

