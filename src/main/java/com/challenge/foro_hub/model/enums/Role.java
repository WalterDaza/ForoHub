package com.challenge.foro_hub.model.enums;

import java.util.Arrays;
import java.util.List;

public enum Role {

    ESTUDIANTE(Arrays.asList(
            Permission.CREATE_ONE_TOPICO,
            Permission.LIST_TOPICOS,
            Permission.BY_ID_TOPICO,
            Permission.UPDATE_TOPICO
    )),
    PROFESOR(Arrays.asList(
            Permission.CREATE_ONE_TOPICO,
            Permission.LIST_TOPICOS,
            Permission.BY_ID_TOPICO,
            Permission.UPDATE_TOPICO
    )),
    ADMINISTRADOR(Arrays.asList(
            Permission.CREATE_ONE_CURSO,
            Permission.CREATE_ONE_TOPICO,
            Permission.LIST_TOPICOS,
            Permission.BY_ID_TOPICO,
            Permission.UPDATE_TOPICO
    ));

    private List<Permission> permissions;

    Role(List<Permission> permissions) {
        this.permissions = permissions;
    }

    public List<Permission> getPermissions() {
        return permissions;
    }

    public void setPermissions(List<Permission> permissions) {
        this.permissions = permissions;
    }
}
