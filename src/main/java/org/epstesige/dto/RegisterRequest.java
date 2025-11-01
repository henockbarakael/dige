package org.epstesige.dto;

import org.eclipse.microprofile.openapi.annotations.media.Schema;

@Schema(description = "Register request payload")
public class RegisterRequest {

    @Schema(required = true, example = "jdoe")
    public String username;

    @Schema(required = true, example = "jdoe@example.com")
    public String email;

    @Schema(required = true, example = "S3cur3P@ss!")
    public String password;

    @Schema(example = "John")
    public String firstName;

    @Schema(example = "Doe")
    public String lastName;

    @Schema(example = "+243900000000")
    public String phone;

    @Schema(example = "USER") // Optionnel ; par défaut USER
    public String roles;

    // IDs optionnels si tu veux les capter dès l'inscription
    public Long provinceId;
    public Long provedId;
    public Long sousProvedId;
    public Long territoireId;
    public Long pictureId;
}
