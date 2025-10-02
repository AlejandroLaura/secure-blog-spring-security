package com.todocode.academy.secure_blog_api.service;

import com.todocode.academy.secure_blog_api.model.Role;
import com.todocode.academy.secure_blog_api.model.UserSec;
import com.todocode.academy.secure_blog_api.reposiroty.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
@RequiredArgsConstructor
@Transactional
public class UserServiceImpl implements UserService{

    private final UserRepository userRepository;
    private final RoleService roleService;
    private final PasswordEncoder passwordEncoder;

    @Override
    public Optional<UserSec> findById(Long id) {

        return userRepository.findById(id);
    }

    @Override
    public List<UserSec> findAll() {

        return userRepository.findAll();
    }

    @Override
    public UserSec save(UserSec userSec) {
        //encriptamos el password
        userSec.setPassword((this.encriptPassword(userSec.getPassword())));
        //validamos roles
        Set<Role> validatedRoles = new HashSet<>();
        for(Role rol : userSec.getRolesList()){
            Role existingRole = roleService.findById(rol.getId())
                    .orElseThrow(() -> new RuntimeException("Role not found with id " + rol.getId()));
            validatedRoles.add(existingRole);
        }
        userSec.setRolesList(validatedRoles);
        return userRepository.save(userSec);
    }

    @Override
    public void deleteById(Long id) {
        //Buscamos si existe el User, si no -> exception
        UserSec existingUser = this.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id" + id));
        userRepository.deleteById(existingUser.getId());
    }

    @Override
    public UserSec update(UserSec userSec) {
        //Buscamos si existe el User, si no -> Exception
        UserSec existingUser = this.findById(userSec.getId())
                .orElseThrow(() -> new RuntimeException("User not found with " + userSec.getId()));
        // Actualizamos los campos
        existingUser.setUsername(userSec.getUsername());
        existingUser.setEmail(userSec.getEmail());
        existingUser.setPassword(this.encriptPassword(userSec.getPassword()));
        existingUser.setEnabled(userSec.isEnabled());
        existingUser.setAccountNonExpired(userSec.isAccountNonExpired());
        existingUser.setAccountNonLocked(userSec.isAccountNonLocked());
        existingUser.setCredentialsNonExpired(userSec.isCredentialsNonExpired());
        //validamos roles y seteamos la lista de Roles completamente nueva
        Set<Role> updatedRoles = new HashSet<>();
        for (Role rol : userSec.getRolesList()){
            Role existingRole = roleService.findById(rol.getId())
                    .orElseThrow(() -> new RuntimeException("Role not found with id " + rol.getId()));
            updatedRoles.add(existingRole);
        }
        existingUser.setRolesList(updatedRoles);
        return this.save(existingUser);
    }

    @Override
    public UserSec partialUpdate(Long id, Map<String, Object> updates) {
        //Buscamos si existe el User, si no -> Exception
        UserSec existingUser = this.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id" + id));

        //recorremos los campos a actualizar
        updates.forEach((campo, valor) -> {
            switch (campo){
                case "username":
                    existingUser.setUsername((String) valor);
                    break;
                case "email":
                    existingUser.setEmail((String) valor);
                    break;
                case "password":
                    existingUser.setPassword(this.encriptPassword((String) valor));
                    break;
                case "enabled":
                    existingUser.setEnabled((Boolean) valor);
                    break;
                case "accountNonExpired":
                    existingUser.setAccountNonExpired((Boolean) valor);
                    break;
                case "accountNonLocked":
                    existingUser.setAccountNonLocked((Boolean) valor);
                    break;
                case  "credentialsNonExpired":
                    existingUser.setCredentialsNonExpired((Boolean) valor);
                    break;
                case "rolesList":
                    List<Map<String, Object>> roles = (List<Map<String, Object>>) valor;
                    Set<Role> updatedRoles = new HashSet<>();
                    for (Map<String, Object> rol: roles){
                        Long role_id = ((Number) rol.get("id")).longValue();
                        Role existingRol = roleService.findById(role_id)
                                .orElseThrow(() -> new RuntimeException("Role not found with id" + role_id));
                        updatedRoles.add(existingRol);
                    }
                    existingUser.setRolesList(updatedRoles);
                    break;
            }
        });
        return this.save(existingUser);
    }

    @Override
    public String encriptPassword(String password) {
        return passwordEncoder.encode(password);
    }
}
