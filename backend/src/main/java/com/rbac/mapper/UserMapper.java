package com.rbac.mapper;

import com.rbac.dto.AuthDTOs;
import com.rbac.entity.User;
import org.mapstruct.*;

import java.time.format.DateTimeFormatter;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface UserMapper {

    @Mapping(target = "role", expression = "java(user.getRole().getRoleName().name().replace(\"ROLE_\", \"\"))")
    @Mapping(target = "createdAt", expression = "java(user.getCreatedAt() != null ? user.getCreatedAt().format(java.time.format.DateTimeFormatter.ofPattern(\"yyyy-MM-dd HH:mm\")) : null)")
    AuthDTOs.UserProfileDTO toUserProfileDTO(User user);
}
