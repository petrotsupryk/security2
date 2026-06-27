package petro.security2.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.NullValuePropertyMappingStrategy;
import petro.security2.model.dto.RoleDto;
import petro.security2.model.dto.UserProfileDto;
import petro.security2.model.entity.Role;
import petro.security2.model.entity.User;
import petro.security2.model.enums.RegistrationStatus;
import petro.security2.model.request.RegistrationRequest;

import java.util.List;

@Mapper(
        componentModel = "spring",
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE,
        imports = {Object.class, RegistrationStatus.class}
)
public interface UserMapper {
    @Mapping(target = "password", ignore = true)
    @Mapping(target = "roles", ignore = true)
    @Mapping(target = "registrationStatus", expression = "java(registrationStatus.ACTIVE)")
    User convertRegistrationRequestToUser(RegistrationRequest registrationRequest);

    @Mapping(target = "token", source = "token")
    @Mapping(target = "refreshToken", source = "refreshToken")
    @Mapping(target = "roles", source = "java(convertRolesToRoleDto(user.getRoles()))")
    UserProfileDto convertUserToUserProfileDto(User user, String token, String refreshToken);

    default List<RoleDto> convertRolesToRoleDto(List<Role> roles) {
        return roles.stream()
                .map(role -> new RoleDto(role.getId(), role.getName()))
                .toList();
    }
}
