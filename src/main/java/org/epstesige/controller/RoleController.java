package org.epstesige.controller;

import jakarta.transaction.Transactional;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.epstesige.dto.UserRoleDTO;
import org.epstesige.models.Role;
import org.epstesige.models.User;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Path("/roles")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class RoleController {

    @GET
    public Response getAllRoles() {
        List<Role> roles = Role.listAll();
        return Response.ok(roles).build();
    }

    @GET
    @Path("/{id}")
    public Response getRoleById(@PathParam("id") Long id) {
        Role role = Role.findById(id);
        if (role == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(role).build();
    }

    @POST
    @Transactional
    public Response createRole(Role role) {
        if (role.name == null || role.name.isBlank()) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("Le nom du rôle est obligatoire").build();
        }

        Role existingRole = Role.findByName(role.name);
        if (existingRole != null) {
            return Response.status(Response.Status.CONFLICT)
                    .entity("Un rôle avec ce nom existe déjà").build();
        }

        role.persist();
        return Response.status(Response.Status.CREATED).entity(role).build();
    }

    @PUT
    @Path("/{id}")
    @Transactional
    public Response updateRole(@PathParam("id") Long id, Role updatedRole) {
        Role role = Role.findById(id);
        if (role == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }

        if (updatedRole.name != null && !updatedRole.name.isBlank()) {
            Role existingRole = Role.findByName(updatedRole.name);
            if (existingRole != null && !existingRole.id.equals(id)) {
                return Response.status(Response.Status.CONFLICT)
                        .entity("Un rôle avec ce nom existe déjà").build();
            }
            role.name = updatedRole.name;
        }

        if (updatedRole.description != null) {
            role.description = updatedRole.description;
        }

        return Response.ok(role).build();
    }

    @DELETE
    @Path("/{id}")
    @Transactional
    public Response deleteRole(@PathParam("id") Long id) {
        Role role = Role.findById(id);
        if (role == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }

        // Vérifier si le rôle est utilisé par des utilisateurs avant de supprimer
        long userCount = User.count("roles like ?1", "%" + role.name + "%");
        if (userCount > 0) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("Ce rôle est attribué à des utilisateurs et ne peut pas être supprimé").build();
        }

        role.delete();
        return Response.noContent().build();
    }

    @GET
    @Path("/user/{userId}")
    public Response getUserRoles(@PathParam("userId") Long userId) {
        User user = User.findById(userId);
        if (user == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }

        Set<String> roles = user.roles != null ? 
            Set.of(user.roles.split("[,;\\s]+")) : 
            Set.of();
            
        return Response.ok(new UserRoleDTO(userId, roles)).build();
    }

    @POST
    @Path("/assign")
    @Transactional
    public Response assignRolesToUser(UserRoleDTO userRoleDTO) {
        User user = User.findById(userRoleDTO.userId);
        if (user == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }

        // Valider que tous les rôles existent
        for (String roleName : userRoleDTO.roles) {
            if (Role.findByName(roleName) == null) {
                return Response.status(Response.Status.BAD_REQUEST)
                        .entity("Le rôle '" + roleName + "' n'existe pas").build();
            }
        }

        // Convertir le Set en String séparé par des virgules
        String rolesString = String.join(",", userRoleDTO.roles);
        user.roles = rolesString;
        
        return Response.ok(new UserRoleDTO(user.id, userRoleDTO.roles)).build();
    }

    @GET
    @Path("/predefined")
    public Response getPredefinedRoles() {
        return Response.ok(List.of(
            "super_admin",
            "admin_user",
            "superv_national",
            "superv_provincial",
            "superv_provinceeducationelle",
            "superv_sous_division",
            "encodeur"
        )).build();
    }
}