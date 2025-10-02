package com.todocode.academy.secure_blog_api.service;

import com.todocode.academy.secure_blog_api.model.Permission;
import com.todocode.academy.secure_blog_api.reposiroty.PermissionRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class PermissionServiceImpl implements PermissionService{

    private final PermissionRepository permissionRepository;

    @Override
    public Optional<Permission> findById(Long id) {
        return permissionRepository.findById(id);
    }

    @Override
    public List<Permission> findAll() {
        return permissionRepository.findAll();
    }

    @Override
    public Permission save(Permission permission) {
        return permissionRepository.save(permission);
    }

    @Override
    public void deleteById(Long id) {
        //chequeamos si existe el permiso y luego borramos y sino existe lanzamos una excepcion
        Permission existingPermission = this.findById(id)
                .orElseThrow(() -> new RuntimeException(("Permission not found with id" + id)));
        permissionRepository.deleteById(existingPermission.getId());

    }

    @Override
    public Permission update(Permission permission) {
        //Buscar si existe el Permiso, si no -> eception
        Permission existingPermission = this.findById(permission.getId())
                .orElseThrow(() -> new RuntimeException("Pemission not found with id" + permission.getId()));
        //seteamos las correcines o updates que solo es el nombre en este caso
        existingPermission.setName(permission.getName());
        return this.save(existingPermission);
    }

    @Override
    public Permission partialUpdate(Long id, Map<String, Object> updates) {
        //Buscamos si existe el Permiso, sino -> exeption
        Permission existingPermission = this.findById(id)
                .orElseThrow(() -> new RuntimeException("Permission not found with id" + id));
        //recorrer los datos a actualizar
        updates.forEach((campo, valor) -> {
            switch (campo){
                case "name":
                    existingPermission.setName((String) valor);
                    break;
            }
        });
        return this.save(existingPermission);
    }
}
