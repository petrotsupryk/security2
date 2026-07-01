package petro.security2.service;

import petro.security2.model.dto.UserProfileDto;
import petro.security2.model.request.LoginRequest;
import petro.security2.model.request.RegistrationRequest;
import petro.security2.model.response.CustomResponse;

public interface AuthService {
    CustomResponse<UserProfileDto> login(LoginRequest loginRequest);

    CustomResponse<UserProfileDto> registration(RegistrationRequest registrationRequest);

    CustomResponse<UserProfileDto> refreshToken(String refreshToken);
}
