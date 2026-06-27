package petro.security2.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import petro.security2.model.dto.UserProfileDto;
import petro.security2.model.request.LoginRequest;
import petro.security2.model.request.RegistrationRequest;
import petro.security2.model.response.CustomResponse;
import petro.security2.repository.RoleRepository;
import petro.security2.repository.UserRepository;
import petro.security2.security.JwtTokenProvider;
import petro.security2.service.AuthService;
import petro.security2.service.RefreshTokenService;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final JwtTokenProvider jwtTokenProvider;
    private final RefreshTokenService refreshTokenService;

    @Override
    public CustomResponse<UserProfileDto> login(LoginRequest loginRequest) {
        return null;
    }

    @Override
    public CustomResponse<UserProfileDto> registration(RegistrationRequest registrationRequest) {
        return null;
    }

    @Override
    public CustomResponse<UserProfileDto> refreshToken(String token) {
        return null;
    }
}
