// File: src/main/java/org/epstesige/controller/LoginRequest.java
package org.epstesige.controller;

import org.eclipse.microprofile.openapi.annotations.media.Schema;

@Schema(description = "Login request payload")
public class LoginRequest {
    @Schema(required = true, example = "username")
    public String username;

    @Schema(required = true, example = "password")
    public String password;
}