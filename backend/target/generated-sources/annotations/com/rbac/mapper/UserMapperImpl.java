package com.rbac.mapper;

import com.rbac.dto.AuthDTOs;
import com.rbac.entity.User;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-03-14T12:56:44+0530",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 22.0.2 (Oracle Corporation)"
)
@Component
public class UserMapperImpl implements UserMapper {

    @Override
    public AuthDTOs.UserProfileDTO toUserProfileDTO(User user) {
        if ( user == null ) {
            return null;
        }

        AuthDTOs.UserProfileDTO.UserProfileDTOBuilder userProfileDTO = AuthDTOs.UserProfileDTO.builder();

        userProfileDTO.id( user.getId() );
        userProfileDTO.name( user.getName() );
        userProfileDTO.email( user.getEmail() );

        userProfileDTO.role( user.getRole().getRoleName().name().replace("ROLE_", "") );
        userProfileDTO.createdAt( user.getCreatedAt() != null ? user.getCreatedAt().format(java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")) : null );

        return userProfileDTO.build();
    }
}
