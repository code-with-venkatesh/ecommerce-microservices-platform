package org.example.user_auth_service.services;

import org.antlr.v4.runtime.misc.Pair;
import org.example.user_auth_service.models.User;

public interface IAuthService {
    User signup(String name,String email,String password,String phoneNumber);

    Pair<User,String> login(String email, String password);

    Boolean validateToken(String token);
}
