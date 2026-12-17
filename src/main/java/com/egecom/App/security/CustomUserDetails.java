package com.egecom.App.security;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.User;

import java.util.Collection;

public class CustomUserDetails extends User {

    private final Integer idSite;
    private final String nomSite;

    public CustomUserDetails(String username, String password, Collection<? extends GrantedAuthority> authorities, Integer idSite, String nomSite) {
        super(username, password, authorities);
        this.idSite = idSite;
        this.nomSite = nomSite;
    }

    public Integer getIdSite() {
        return idSite;
    }

    public String getNomSite() {
        return nomSite;
    }
}