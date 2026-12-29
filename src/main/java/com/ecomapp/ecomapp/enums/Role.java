package com.ecomapp.ecomapp.enums;

import lombok.Getter;

import java.util.Set;

@Getter
public enum Role {
    ADMIN(Set.of(Permission.USER_DELETE, Permission.USER_READ, Permission.USER_UPDATE, Permission.USER_WRITE)),
    VENDOR(Set.of(Permission.USER_DELETE, Permission.USER_READ, Permission.USER_UPDATE, Permission.USER_WRITE)),
    CUSTOMER(Set.of( Permission.USER_READ, Permission.USER_WRITE));
    private final Set<Permission> permissions;

    Role(Set<Permission> permissions) {
        this.permissions = permissions;
    }
}
