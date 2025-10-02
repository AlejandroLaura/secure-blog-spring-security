package com.todocode.academy.secure_blog_api.service;


import com.todocode.academy.secure_blog_api.model.Permission;
import com.todocode.academy.secure_blog_api.model.Role;
import com.todocode.academy.secure_blog_api.reposiroty.RoleRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
@RequiredArgsConstructor
@Transactional
public class RoleServiceImpl implements RoleService {

    private  final RoleRepository roleRepository;
    private  final PermissionService permissionService;

    @Override
    public Optional<Role> findById(Long id) {
        return roleRepository.findById(id);
    }

    @Override
    public List<Role> findAll() {
        return roleRepository.findAll();
    }

    @Override
    public Role save(Role role) {
        //validamos permisos
        Set<Permission> validatedPermissions = new HashSet<>();
        for (Permission permission : role.getPermissionList()){
            Permission existingPermission = permissionService.findById(permission.getId())
                    .orElseThrow(() -> new RuntimeException("Permission not found with id " + permission.getId()));

            validatedPermissions.add(existingPermission);
        }
        role.setPermissionList(validatedPermissions);
        return roleRepository.save(role);
    }

    @Override
    public void deleteById(Long id) {
        //Buscamos si existe el User, si no -> Exception
        Role existingRole = this.findById(id)
                .orElseThrow(() -> new RuntimeException("Role not found with id" + id));
        roleRepository.deleteById(existingRole.getId());
    }

    @Override
    public Role update(Role role) {
        //Buscamos si existe el Role, si no -> exception
        Role existingRole = this.findById(role.getId())
                .orElseThrow(() -> new RuntimeException("Role not found with id" + role.getId()));
        //Actualizamos los campos
        existingRole.setName(role.getName());
        //validamos roles setamos la lista de permisos completamente nueva
        Set<Permission> updatedPermissions = new HashSet<>();
        for(Permission permi : role.getPermissionList()){
            Permission existingPermission = permissionService.findById(permi.getId())
                    .orElseThrow(() -> new RuntimeException("Permission not found with id " + permi.getId()));
            updatedPermissions.add(permi);
        }
        existingRole.setPermissionList(updatedPermissions);
        return this.save(existingRole);
    }

    @Override
    public Role partialUpdate(Long id, Map<String, Object> updates) {
        //Buscamos si existe el Role, si no -> Exception
        Role existingRole = this.findById(id)
                .orElseThrow(() -> new RuntimeException("Role not fond with id" + id));
        //recorrer los campos a actualizar
        updates.forEach((campo, valor) -> {
            switch (campo){
                case "name":
                    existingRole.setName((String) valor);
                    break;
                case "permissionList":
                    List<Map<String, Object>> permissions = (List<Map<String, Object>>) valor;
                    Set<Permission> updatedPermissions = new HashSet<>();
                    for(Map<String, Object> permissionMap : permissions){
                        Long permission_id = ((Number) permissionMap.get("id")).longValue();
                        Permission permission = permissionService.findById(permission_id)
                                .orElseThrow(() -> new RuntimeException("Permission not found with " + permission_id));
                        updatedPermissions.add(permission);
                    }
                    existingRole.setPermissionList(updatedPermissions);
                    break;
            }
        });
        return this.save(existingRole);
    }
}
