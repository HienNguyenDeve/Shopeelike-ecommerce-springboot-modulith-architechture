package com.nguyenhien.shopeelike.infrastructure.adapter.security;

import org.springframework.security.core.Authentication;

public interface ITokenService {
    String generateToken(Authentication authentication);
    Authentication getAuthentication(String token);
}
