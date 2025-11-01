package org.epstesige.dto;

public class UserCreationDTO {
    public boolean isDeleted;
    public String slug;
    public String about;
    public String firstName;
    public String lastName;
    public boolean active;
    public String phone;
    public String email;
    public String roles;
    public String username;
    public Long territoireId;
    public Long pictureId;
    public Long sousProvedId;
    public Long provedId;
    public Long provinceId;
    public String password; // This will be mapped to mdp internally
}
