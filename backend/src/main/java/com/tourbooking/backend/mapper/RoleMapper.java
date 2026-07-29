package com.tourbooking.backend.mapper;

import com.tourbooking.backend.dto.role.RoleResponse;
import com.tourbooking.backend.entity.Role;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface RoleMapper {

    @Mapping(source = "name",target = "role")
    RoleResponse toRoleResponse(Role role);
}
