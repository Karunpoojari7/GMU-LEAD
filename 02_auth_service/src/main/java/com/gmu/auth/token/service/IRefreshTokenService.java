package com.gmu.auth.token.service;

import com.gmu.auth.token.entity.RefreshToken;
import com.gmu.auth.users.entity.Users;

public interface IRefreshTokenService {

	RefreshToken createToken(Users user);

	RefreshToken validateToken(String token);

	void revokeToken(String token);

	void revokeAllTokens(Long userId);

}
