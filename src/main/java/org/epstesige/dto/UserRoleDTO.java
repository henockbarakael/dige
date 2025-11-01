package org.epstesige.dto;

import java.util.Set;

public class UserRoleDTO {
    public Long userId;
    public Set<String> roles;

    public UserRoleDTO() {
    }

    public UserRoleDTO(Long userId, Set<String> roles) {
        this.userId = userId;
        this.roles = roles;
    }
}
