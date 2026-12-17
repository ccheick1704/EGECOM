package com.egecom.App.security;

import com.egecom.App.entity.Utilisateur;
import com.egecom.App.repository.UtilisateurRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Collections;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {

    private final UtilisateurRepository utilisateurRepository;

    @Override
    public UserDetails loadUserByUsername(String nomUtilisateur) throws UsernameNotFoundException {
        Utilisateur utilisateur = utilisateurRepository.findByNomUtilisateur(nomUtilisateur)
                .orElseThrow(() -> new UsernameNotFoundException("Utilisateur non trouvé : " + nomUtilisateur));

        Integer idSite = (utilisateur.getSite() != null) ? utilisateur.getSite().getIdSite() : null;
        String nomSite = (utilisateur.getSite() != null) ? utilisateur.getSite().getNom() : "Direction (Tous les sites)";

        return new CustomUserDetails(
                utilisateur.getNomUtilisateur(),
                utilisateur.getMotDePasse(),
                Collections.singletonList(new SimpleGrantedAuthority("ROLE_" + utilisateur.getRole().getNom().toUpperCase())),
                idSite,
                nomSite
        );
    }
}