package com.todocode.academy.secure_blog_api.service;

import com.todocode.academy.secure_blog_api.dto.AuthLoginRequestDTO;
import com.todocode.academy.secure_blog_api.dto.AuthResponseDTO;
import com.todocode.academy.secure_blog_api.model.UserSec;
import com.todocode.academy.secure_blog_api.reposiroty.UserRepository;
import com.todocode.academy.secure_blog_api.utils.JwtUtils;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class UserDetailsServiceImpl implements UserDetailsService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtils jwtUtils;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        System.out.println(">>> Entró a loadUserByUsername con username: " + username);
        //buscamos el usuario de la BD
        UserSec userSec = userRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found with username " + username));

        System.out.println(">>> Usuario encontrado: " + userSec.getUsername());
        System.out.println(">>> Password en DB (hash): " + userSec.getPassword());

        // 🔎 Test: simulamos que el cliente manda "1234"
        String rawPassword = "perryloco12"; // <-- acá ponés lo que estás mandando en Postman
        boolean matches = passwordEncoder.matches(rawPassword, userSec.getPassword());
        System.out.println(">>> Coinciden la contraseña del request con la DB? " + matches);

        //transformamos Roles y Permisos a authorities
        List<SimpleGrantedAuthority> authorities = new ArrayList<>();

        userSec.getRolesList()
                .forEach(role -> authorities.add(new SimpleGrantedAuthority("ROLE_".concat(role.getName()))));

        userSec.getRolesList().stream()
                .flatMap(role -> role.getPermissionList().stream())
                .forEach(permission -> authorities.add(new SimpleGrantedAuthority(permission.getName())));

        //por ultimo retornamos el user de spring security

        return new User(userSec.getUsername(),
                userSec.getPassword(),
                userSec.isEnabled(),
                userSec.isAccountNonExpired(),
                userSec.isCredentialsNonExpired(),
                userSec.isAccountNonLocked(),
                authorities);
    }
    //Metodo login
    public AuthResponseDTO loginUser(AuthLoginRequestDTO authLoginRequest){

        //recuperamo nombre de usuario y contraseña
        String username = authLoginRequest.username();
        String password = authLoginRequest.password();

        Authentication authentication = this.authenticate(username, password);

        SecurityContextHolder.getContext().setAuthentication(authentication);
        String accessToken = jwtUtils.createToken(authentication);
        AuthResponseDTO authResponseDTO = new AuthResponseDTO(username, "login ok", accessToken, true);
        return authResponseDTO;
    }
    //metodo authenticate
    public Authentication authenticate(String username, String password){
        //Buscamos al usuario
        UserDetails userDetails = this.loadUserByUsername(username);

        if (userDetails == null){
            throw new BadCredentialsException("Invalid username or password");

        }

        if (!passwordEncoder.matches(password, userDetails.getPassword())){
            throw new BadCredentialsException("Invalid password");
        }
        return new UsernamePasswordAuthenticationToken(username, userDetails.getPassword(), userDetails.getAuthorities());
    }

}
