package com.denischiguichon.model;

public class Usuario {
    private String nombreUsuario;
    private String password;
    private String nombreCompleto;
    private Rol role;
    
    public Usuario() {
        
    }

    public Usuario(String nombreUsuario, String password, String nombreCompleto, Rol role) {
        this.nombreUsuario = nombreUsuario;
        this.password = password;
        this.nombreCompleto = nombreCompleto;
        this.role = role;
    }

}
