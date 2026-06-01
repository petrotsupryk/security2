package petro.security2.service;

import petro.security2.model.entity.RefreshToken;
import petro.security2.model.entity.User;

public interface RefreshTokenService {
    RefreshToken generateOrUpdaterefreshToken(User user);

    RefreshToken validateRefreshToken(String token);
}
