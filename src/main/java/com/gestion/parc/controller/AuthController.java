package com.gestion.parc.controller;

import com.gestion.parc.entity.Role;
import com.gestion.parc.entity.Utilisateur;
import com.gestion.parc.repository.RoleRepository;
import com.gestion.parc.repository.UtilisateurRepository;
import com.gestion.parc.security.JwtUtil;
import com.gestion.parc.security.LoginRequest;
import com.gestion.parc.security.LoginResponse;
import com.gestion.parc.security.RegisterRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private UtilisateurRepository utilisateurRepository;

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {
        try {
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(request.getEmail(), request.getMotDePasse())
            );
        } catch (BadCredentialsException e) {
            return ResponseEntity.status(401).body("Email ou mot de passe incorrect");
        }

        Utilisateur utilisateur = utilisateurRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("Utilisateur non trouve"));

        if (!utilisateur.isActif()) {
            return ResponseEntity.status(403).body("Votre compte est en attente de validation par un administrateur");
        }

        String token = jwtUtil.generateToken(utilisateur.getEmail(), utilisateur.getRole().getNom());

        LoginResponse response = new LoginResponse(
                utilisateur.getId(),
                token,
                utilisateur.getEmail(),
                utilisateur.getRole().getNom()
        );

        return ResponseEntity.ok(response);
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterRequest request) {
        if (utilisateurRepository.findByEmail(request.getEmail()).isPresent()) {
            return ResponseEntity.status(400).body("Cet email est deja utilise");
        }

        Role roleBeneficiaire = roleRepository.findByNom("BENEFICIAIRE");
        if (roleBeneficiaire == null) {
            return ResponseEntity.status(500).body("Role BENEFICIAIRE non trouve en base");
        }

        Utilisateur nouvelUtilisateur = new Utilisateur();
        nouvelUtilisateur.setNom(request.getNom());
        nouvelUtilisateur.setPrenom(request.getPrenom());
        nouvelUtilisateur.setEmail(request.getEmail());
        nouvelUtilisateur.setMotDePasse(passwordEncoder.encode(request.getMotDePasse()));
        nouvelUtilisateur.setRole(roleBeneficiaire);
        nouvelUtilisateur.setActif(false);
        nouvelUtilisateur.setDateCreation(LocalDateTime.now());

        utilisateurRepository.save(nouvelUtilisateur);

        return ResponseEntity.ok("Inscription reussie. Votre compte est en attente de validation par un administrateur.");
    }
}