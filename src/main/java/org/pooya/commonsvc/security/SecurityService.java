package org.pooya.commonsvc.security;


public interface SecurityService {
    boolean checkToken(String token);

    boolean hasActiveSession(String username);
}

