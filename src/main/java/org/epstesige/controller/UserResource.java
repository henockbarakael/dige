package org.epstesige.controller;

import jakarta.transaction.Transactional;
import jakarta.ws.rs.*;
import org.jboss.logging.Logger;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.epstesige.dto.RegisterRequest;
import org.epstesige.dto.UserCreationDTO;
import org.epstesige.models.User;
import io.quarkus.panache.common.Sort;
import io.quarkus.security.Authenticated;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

import at.favre.lib.crypto.bcrypt.BCrypt;
import jakarta.inject.Inject;
import org.eclipse.microprofile.config.inject.ConfigProperty;
import org.epstesige.security.JwtService;

@Path("/users")
@Produces(MediaType.APPLICATION_JSON)
public class UserResource {

    private static final Logger LOG = Logger.getLogger(FormStController.class);
    @Inject
    JwtService jwtService;

    @ConfigProperty(name = "jwt.expires-in", defaultValue = "7200")
    long jwtExpiresIn;

    @ConfigProperty(name = "jwt.issuer", defaultValue = "http://localhost")
    String jwtIssuer;

    private static final Logger log = Logger.getLogger(UserResource.class);
    private static final int DEFAULT_PAGE = 0;
    private static final int DEFAULT_PAGE_SIZE = 20;

    @GET
    public Response getUsers(
            @QueryParam("page") @DefaultValue("0") int page,
            @QueryParam("size") @DefaultValue("20") int size,
            @QueryParam("sort") @DefaultValue("name") String sortField,
            @QueryParam("direction") @DefaultValue("asc") String direction) {

        if (page < 0)
            page = DEFAULT_PAGE;
        if (size <= 0 || size > 100)
            size = DEFAULT_PAGE_SIZE;

        // Direction
        Sort.Direction dir = "desc".equalsIgnoreCase(direction)
                ? Sort.Direction.Descending
                : Sort.Direction.Ascending;

        // Whitelist de colonnes valides côté entité (pas "name" qui n’existe pas en DB)
        String sf = (sortField == null) ? "createdAt" : sortField.trim();
        String sfLower = sf.toLowerCase();

        Sort sort;
        switch (sfLower) {
            case "name":
                // On accepte ?sort=name mais on le mappe vers lastName puis firstName
                sort = Sort.by("lastName", dir).and("firstName", dir);
                break;
            case "firstname":
            case "first_name":
                sort = Sort.by("firstName", dir);
                break;
            case "lastname":
            case "last_name":
                sort = Sort.by("lastName", dir);
                break;
            case "email":
                sort = Sort.by("email", dir);
                break;
            case "username":
                sort = Sort.by("username", dir);
                break;
            case "createdat":
            case "created_at":
                sort = Sort.by("createdAt", dir);
                break;
            case "updatedat":
            case "updated_at":
                sort = Sort.by("updatedAt", dir);
                break;
            default:
                // fallback sûr
                sort = Sort.by("createdAt", dir);
        }

        // AUCUN filtre : seulement les non-supprimés (si tu veux vraiment tout, enlève
        // la clause)
        var userQuery = User.find("isDeleted = false", sort);

        var users = userQuery.page(page, size).list();
        long totalCount = userQuery.count();
        int totalPages = (int) Math.ceil((double) totalCount / size);

        Map<String, Object> response = new HashMap<>();
        response.put("content", users);
        response.put("page", page);
        response.put("size", size);
        response.put("totalElements", totalCount);
        response.put("totalPages", totalPages);
        response.put("sort", sortField + "," + direction);

        return Response.ok(response).build();
    }

    @GET
    @Path("/by-territoire/{territoireId}")
    public Response getByTerritoire(
            @PathParam("territoireId") Long territoireId,
            @QueryParam("page") @DefaultValue("0") int page,
            @QueryParam("size") @DefaultValue("20") int size) {

        var userQuery = User.find("fk_territoire_id = ?1 AND is_deleted = false", territoireId);
        var users = userQuery.page(page, size).list();
        long totalCount = userQuery.count();

        Map<String, Object> response = new HashMap<>();
        response.put("content", users);
        response.put("page", page);
        response.put("size", size);
        response.put("totalElements", totalCount);
        response.put("totalPages", (int) Math.ceil((double) totalCount / size));

        return Response.ok(response).build();
    }

    @GET
    @Path("/{id}")
    public User get(@PathParam("id") Long id) {
        return User.findById(id);
    }

    @POST
    @Transactional
    public Response create(UserCreationDTO userDTO) {
        User existingUserByUsername = User.find("username", userDTO.username).firstResult();
        if (existingUserByUsername != null) {
            Map<String, String> errorResponse = new HashMap<>();
            errorResponse.put("error", "Conflict");
            errorResponse.put("message", "User with username " + userDTO.username + " already exists.");
            return Response.status(Response.Status.CONFLICT).entity(errorResponse).build();
        }

        User existingUserByEmail = User.find("email", userDTO.email).firstResult();
        if (existingUserByEmail != null) {
            Map<String, String> errorResponse = new HashMap<>();
            errorResponse.put("error", "Conflict");
            errorResponse.put("message", "User with email " + userDTO.email + " already exists.");
            return Response.status(Response.Status.CONFLICT).entity(errorResponse).build();
        }

        User user = new User();
        user.isDeleted = userDTO.isDeleted;
        user.slug = userDTO.slug;
        user.about = userDTO.about;
        user.firstName = userDTO.firstName;
        user.lastName = userDTO.lastName;
        user.active = userDTO.active;
        user.phone = userDTO.phone;
        user.email = userDTO.email;
        user.roles = userDTO.roles;
        user.username = userDTO.username;
        user.territoireId = userDTO.territoireId;
        user.pictureId = userDTO.pictureId;
        user.sousProvedId = userDTO.sousProvedId;
        user.provedId = userDTO.provedId;
        user.provinceId = userDTO.provinceId;

        String plaintextPassword = userDTO.password;
        if (plaintextPassword != null) {
            user.mdp = plaintextPassword;
            String hashedPassword = BCrypt.withDefaults().hashToString(12, plaintextPassword.toCharArray());
            user.password = hashedPassword;
        }


        if (user.slug == null && user.username != null) {
            user.slug = user.username.toLowerCase().replace(" ", "-");
        }

        log.info("Persisting user: " + user.toString());
        user.persist();

        // Création de la réponse avec les champs demandés
        Map<String, Object> response = new HashMap<>();
        response.put("id", user.id);
        response.put("username", user.username);
        response.put("firstName", user.firstName);
        response.put("lastName", user.lastName); // Inclure le lastname
        response.put("mdp", user.mdp); // Inclure le mot de passe en clair
        response.put("roles", user.roles);

        return Response.status(Response.Status.CREATED).entity(response).build();
    }

    @PUT
    @Path("/{id}")
    @Transactional
    public Response update(@PathParam("id") Long id, User updatedUser) {
        User user = User.findById(id);
        if (user == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }

        if (updatedUser.email != null && !updatedUser.email.equals(user.email)) {
            User existingUser = User.find("email", updatedUser.email).firstResult();
            if (existingUser != null && !existingUser.id.equals(user.id)) {
                Map<String, String> error = new HashMap<>();
                error.put("error", "Email déjà utilisé");
                return Response.status(Response.Status.CONFLICT).entity(error).build();
            }
        }

        if (updatedUser.username != null && !updatedUser.username.equals(user.username)) {
            User existingUser = User.find("username", updatedUser.username).firstResult();
            if (existingUser != null && !existingUser.id.equals(user.id)) {
                Map<String, String> error = new HashMap<>();
                error.put("error", "Nom d'utilisateur déjà utilisé");
                return Response.status(Response.Status.CONFLICT).entity(error).build();
            }
        }

        if (updatedUser.firstName != null)
            user.firstName = updatedUser.firstName;
        if (updatedUser.lastName != null)
            user.lastName = updatedUser.lastName;
        if (updatedUser.email != null) {
            if (!isValidEmail(updatedUser.email)) {
                Map<String, String> error = new HashMap<>();
                error.put("error", "Format d'email invalide");
                return Response.status(Response.Status.BAD_REQUEST).entity(error).build();
            }
            user.email = updatedUser.email;
        }
        if (updatedUser.phone != null)
            user.phone = updatedUser.phone;
        if (updatedUser.about != null)
            user.about = updatedUser.about;
        if (updatedUser.roles != null)
            user.roles = updatedUser.roles;
        if (updatedUser.username != null) {
            if (!isValidUsername(updatedUser.username)) {
                Map<String, String> error = new HashMap<>();
                error.put("error", "Format de nom d'utilisateur invalide");
                return Response.status(Response.Status.BAD_REQUEST).entity(error).build();
            }
            user.username = updatedUser.username;
        }
        if (updatedUser.slug != null)
            user.slug = updatedUser.slug;
        if (updatedUser.pictureId != null)
            user.pictureId = updatedUser.pictureId;
        if (updatedUser.territoireId != null)
            user.territoireId = updatedUser.territoireId;
        if (updatedUser.provinceId != null)
            user.provinceId = updatedUser.provinceId;
        if (updatedUser.provedId != null)
            user.provedId = updatedUser.provedId;
        if (updatedUser.sousProvedId != null)
            user.sousProvedId = updatedUser.sousProvedId;

        if (updatedUser.password != null && !updatedUser.password.isEmpty()) {
            if (!isPasswordStrong(updatedUser.password)) {
                Map<String, String> error = new HashMap<>();
                error.put("error",
                        "Le mot de passe doit contenir au moins 8 caractères, une majuscule, une minuscule et un chiffre");
                return Response.status(Response.Status.BAD_REQUEST).entity(error).build();
            }
            String hashedPassword = BCrypt.withDefaults().hashToString(12, updatedUser.password.toCharArray());
            user.password = hashedPassword;
        }

        user.updatedAt = LocalDateTime.now();
        return Response.ok(user).build();
    }

    @DELETE
    @Path("/{id}")
    @Transactional
    public Response delete(@PathParam("id") Long id) {
        boolean deleted = User.deleteById(id);
        return deleted ? Response.noContent().build() : Response.status(Response.Status.NOT_FOUND).build();
    }

    // @POST
    // @Path("/login")
    // @Transactional
    // public Response login(LoginRequest req) {
    // if (req == null || req.username == null || req.password == null) {
    // return Response.status(Response.Status.BAD_REQUEST)
    // .entity(Map.of("error", "username et password sont requis")).build();
    // }
    // User user = User.find("username = ?1 and isDeleted = false",
    // req.username).firstResult();
    // if (user == null) {
    // user = User.find("email = ?1 and isDeleted = false",
    // req.username).firstResult();
    // }
    // if (user == null) {
    // return Response.status(Response.Status.UNAUTHORIZED)
    // .entity(Map.of("error", "Identifiants invalides")).build();
    // }
    // boolean ok = false;
    // if (user.password != null) {
    // ok = BCrypt.verifyer().verify(req.password.toCharArray(),
    // user.password).verified;
    // }
    // if (!ok && user.mdp != null) {
    // ok = req.password.equals(user.mdp);
    // if (ok) {
    // String hashed = BCrypt.withDefaults().hashToString(12,
    // req.password.toCharArray());
    // user.password = hashed;
    // user.mdp = null;
    // }
    // }
    // if (!ok) {
    // return Response.status(Response.Status.UNAUTHORIZED)
    // .entity(Map.of("error", "Identifiants invalides")).build();
    // }
    // Set<String> roles = Optional.ofNullable(user.roles)
    // .map(r -> Arrays.stream(r.split("[,;\\s]+"))
    // .filter(s -> !s.isBlank())
    // .map(String::trim)
    // .collect(Collectors.toSet()))
    // .orElseGet(() -> Set.of("USER"));
    // String token = jwtService.generateToken(
    // user.username != null ? user.username : String.valueOf(user.id),
    // roles,
    // jwtIssuer,
    // jwtExpiresIn);
    // Map<String, Object> payload = new HashMap<>();
    // payload.put("access_token", token);
    // payload.put("token_type", "Bearer");
    // payload.put("expires_in", jwtExpiresIn);
    // payload.put("user", Map.of(
    // "id", user.id,
    // "username", user.username,
    // "email", user.email,
    // "firstName", user.firstName,
    // "lastName", user.lastName,
    // "roles", roles,
    // "sousProvedId", user.sousProvedId,
    // "provedId", user.provedId,
    // "provinceId", user.provinceId));
    // return Response.ok(payload).build();
    // }

    // bon login au desssu
@POST
@Path("/login")
@Transactional
public Response login(LoginRequest req) {

    LOG.infof("📍 Endpoint appelé: POST /login");
    if (req == null || req.username == null || req.password == null) {
        Map<String, Object> errorMap = new HashMap<>();
        errorMap.put("error", "username et password sont requis");
        return Response.status(Response.Status.BAD_REQUEST).entity(errorMap).build();
    }

    // Recherche par username ou email
    User user = User.find("username = ?1 and isDeleted = false", req.username).firstResult();
    if (user == null) {
        user = User.find("email = ?1 and isDeleted = false", req.username).firstResult();
    }
    if (user == null) {
        Map<String, Object> errorMap = new HashMap<>();
        errorMap.put("error", "Identifiants invalides");
        return Response.status(Response.Status.UNAUTHORIZED).entity(errorMap).build();
    }

    // Vérification du mot de passe
    boolean ok = false;
    if (user.password != null && !user.password.isBlank()) {
        ok = BCrypt.verifyer().verify(req.password.toCharArray(), user.password).verified;
    }
    if (!ok && user.mdp != null && !user.mdp.isBlank()) {
        ok = req.password.equals(user.mdp);
        if (ok) {
            String hashed = BCrypt.withDefaults().hashToString(12, req.password.toCharArray());
            user.password = hashed;
            user.mdp = null;
        }
    }
    if (!ok) {
        Map<String, Object> errorMap = new HashMap<>();
        errorMap.put("error", "Identifiants invalides");
        return Response.status(Response.Status.UNAUTHORIZED).entity(errorMap).build();
    }

    // Rôles avec valeur par défaut si null/vide
    Set<String> roles = Optional.ofNullable(user.roles)
            .map(r -> Arrays.stream(r.split("[,;\\s]+"))
                    .filter(s -> !s.isBlank())
                    .map(String::trim)
                    .collect(Collectors.toSet()))
            .orElseGet(() -> Set.of("USER"));

    // Génération du token JWT
    String token = jwtService.generateToken(
                    user.username != null ? user.username : String.valueOf(user.id),
            roles,
            jwtIssuer,
            jwtExpiresIn);

    // Construction du payload (null-safe)
    Map<String, Object> userMap = new HashMap<>();
    userMap.put("id", user.id);
    userMap.put("username", user.username);
    userMap.put("email", user.email);
    userMap.put("firstName", user.firstName);
    userMap.put("lastName", user.lastName);
    userMap.put("roles", roles);
    userMap.put("sousProvedId", user.sousProvedId);
    userMap.put("provedId", user.provedId);
    userMap.put("provinceId", user.provinceId);

    Map<String, Object> payload = new HashMap<>();
    payload.put("access_token", token);
    payload.put("token_type", "Bearer");
    payload.put("expires_in", jwtExpiresIn);
    payload.put("user", userMap);

    return Response.ok(payload).build();
}


    // @POST
    // @Path("/login")
    // @Transactional
    // public Response login(LoginRequest req) {
    // if (req == null || req.username == null || req.password == null) {
    // return Response.status(Response.Status.BAD_REQUEST)
    // .entity(Map.of("error", "username et password sont requis")).build();
    // }

    // User user = User.find("username = ?1 and isDeleted = false",
    // req.username).firstResult();
    // if (user == null) {
    // user = User.find("email = ?1 and isDeleted = false",
    // req.username).firstResult();
    // }

    // if (user == null) {
    // return Response.status(Response.Status.UNAUTHORIZED)
    // .entity(Map.of("error", "Identifiants invalides")).build();
    // }

    // boolean ok = false;
    // if (user.password != null) {
    // ok = BCrypt.verifyer().verify(req.password.toCharArray(),
    // user.password).verified;
    // }

    // if (!ok && user.mdp != null) {
    // ok = req.password.equals(user.mdp);
    // if (ok) {
    // String hashed = BCrypt.withDefaults().hashToString(12,
    // req.password.toCharArray());
    // user.password = hashed;
    // user.mdp = null;
    // }
    // }

    // if (!ok) {
    // return Response.status(Response.Status.UNAUTHORIZED)
    // .entity(Map.of("error", "Identifiants invalides")).build();
    // }

    // Set<String> roles = Optional.ofNullable(user.roles)
    // .map(r -> Arrays.stream(r.split("[,;\\s]+"))
    // .filter(s -> !s.isBlank())
    // .map(String::trim)
    // .collect(Collectors.toSet()))
    // .orElseGet(() -> Set.of("USER"));

    // String token = jwtService.generateToken(
    // user.username != null ? user.username : String.valueOf(user.id),
    // roles,
    // jwtIssuer,
    // jwtExpiresIn);

    // Map<String, Object> payload = new HashMap<>();
    // payload.put("access_token", token);
    // payload.put("token_type", "Bearer");
    // payload.put("expires_in", jwtExpiresIn);
    // payload.put("user", Map.of(
    // "id", user.id,
    // "username", user.username,
    // "email", user.email,
    // "firstName", user.firstName,
    // "lastName", user.lastName,
    // "roles", roles));

    // return Response.ok(payload).build();
    // }

    @GET
    @Path("/me")
    @Authenticated
    public Response me(@jakarta.ws.rs.core.Context jakarta.ws.rs.core.SecurityContext sc) {
        String principal = (sc.getUserPrincipal() != null) ? sc.getUserPrincipal().getName() : null;
        return Response.ok(Map.of("principal", principal)).build();
    }

    @POST
    @Path("/register")
    @Transactional
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response register(RegisterRequest req) {
        if (req == null || req.username == null || req.username.isBlank() || req.email == null || req.email.isBlank()
                || req.password == null || req.password.isBlank()) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity(Map.of("error", "username, email et password sont requis")).build();
        }

        if (!isValidEmail(req.email)) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity(Map.of("error", "Format d'email invalide")).build();
        }

        if (!isValidUsername(req.username)) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity(Map.of("error", "Format de nom d'utilisateur invalide")).build();
        }

        if (!isPasswordStrong(req.password)) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity(Map.of("error", "Mot de passe faible (min 8, majuscule, minuscule, chiffre)"))
                    .build();
        }

        var byUsername = User.find("username", req.username).firstResult();
        if (byUsername != null) {
            return Response.status(Response.Status.CONFLICT)
                    .entity(Map.of("error", "Nom d'utilisateur déjà utilisé")).build();
        }

        var byEmail = User.find("email", req.email).firstResult();
        if (byEmail != null) {
            return Response.status(Response.Status.CONFLICT)
                    .entity(Map.of("error", "Email déjà utilisé")).build();
        }

        var user = new User();
        user.isDeleted = false;
        user.active = true;
        user.username = req.username;
        user.email = req.email;
        user.firstName = req.firstName;
        user.lastName = req.lastName;
        user.phone = req.phone;
        user.roles = (req.roles == null || req.roles.isBlank()) ? "USER" : req.roles;
        user.slug = (req.username != null) ? req.username.toLowerCase().replace(" ", "-") : null;
        user.provinceId = req.provinceId;
        user.provedId = req.provedId;
        user.sousProvedId = req.sousProvedId;
        user.territoireId = req.territoireId;
        user.pictureId = req.pictureId;
        user.password = BCrypt.withDefaults().hashToString(12, req.password.toCharArray());
        user.mdp = req.password;
        user.persist();

        var rolesSet = parseRoles(user.roles);
        String token = jwtService.generateToken(
                user.username != null ? user.username : String.valueOf(user.id),
                rolesSet,
                jwtIssuer,
                jwtExpiresIn);

        Map<String, Object> payload = new HashMap<>();
        payload.put("access_token", token);
        payload.put("token_type", "Bearer");
        payload.put("expires_in", jwtExpiresIn);
        payload.put("user", Map.of(
                "id", user.id,
                "username", user.username,
                "email", user.email,
                "firstName", user.firstName,
                "lastName", user.lastName,
                "password", user.mdp,
                "roles", rolesSet,
                "active", user.active));

        return Response.status(Response.Status.CREATED).entity(payload).build();
    }

    private Set<String> parseRoles(String rolesStr) {
        if (rolesStr == null || rolesStr.isBlank())
            return Set.of("USER");
        return Arrays.stream(rolesStr.split("[,;\\s]+"))
                .filter(s -> !s.isBlank())
                .map(String::trim)
                .collect(Collectors.toSet());
    }

    private boolean isValidEmail(String email) {
        return email != null && email.contains("@") && email.length() > 5;
    }

    private boolean isValidUsername(String username) {
        return username != null && username.length() >= 3 && username.matches("[a-zA-Z0-9._-]+");
    }

    private boolean isPasswordStrong(String password) {
        return password != null && password.length() >= 8 && password.matches(".*[A-Z].*")
                && password.matches(".*[a-z].*") && password.matches(".*\\d.*");
    }
}
