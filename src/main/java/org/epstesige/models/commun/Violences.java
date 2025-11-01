package org.epstesige.models.commun;

import org.epstesige.models.FormSt;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name = "violences")
public class Violences {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "form_st_id", nullable = true)
    @JsonIgnore
    public FormSt formSt;

    @Column(name = "intimidation_g")
    private Integer intimidationG;

    @Column(name = "intimidation_f")
    private Integer intimidationF;

    @Column(name = "chatiment_g")
    private Integer chatimentG;

    @Column(name = "chatiment_f")
    private Integer chatimentF;

    @Column(name = "harcelement_g")
    private Integer harcelementG;

    @Column(name = "harcelement_f")
    private Integer harcelementF;

    @Column(name = "discrimination_g")
    private Integer discriminationG;

    @Column(name = "discrimination_f")
    private Integer discriminationF;

    @Column(name = "abus_sexuels_g")
    private Integer abusSexuelsG;

    @Column(name = "abus_sexuels_f")
    private Integer abusSexuelsF;

    @Column(name = "autres_violences_g")
    private Integer autresViolencesG;

    @Column(name = "autres_violences_f")
    private Integer autresViolencesF;

    @Column(name = "reunions_pv_violence")
    private String reunionsPvViolence;

    // Getters and Setters

    public FormSt getFormSt() { return formSt; }
    public void setFormSt(FormSt formSt) { this.formSt = formSt; }
    public Integer getIntimidationG() { return intimidationG; }
    public void setIntimidationG(Integer intimidationG) { this.intimidationG = intimidationG; }
    public Integer getIntimidationF() { return intimidationF; }
    public void setIntimidationF(Integer intimidationF) { this.intimidationF = intimidationF; }
    public Integer getChatimentG() { return chatimentG; }
    public void setChatimentG(Integer chatimentG) { this.chatimentG = chatimentG; }
    public Integer getChatimentF() { return chatimentF; }
    public void setChatimentF(Integer chatimentF) { this.chatimentF = chatimentF; }
    public Integer getHarcelementG() { return harcelementG; }
    public void setHarcelementG(Integer harcelementG) { this.harcelementG = harcelementG; }
    public Integer getHarcelementF() { return harcelementF; }
    public void setHarcelementF(Integer harcelementF) { this.harcelementF = harcelementF; }
    public Integer getDiscriminationG() { return discriminationG; }
    public void setDiscriminationG(Integer discriminationG) { this.discriminationG = discriminationG; }
    public Integer getDiscriminationF() { return discriminationF; }
    public void setDiscriminationF(Integer discriminationF) { this.discriminationF = discriminationF; }
    public Integer getAbusSexuelsG() { return abusSexuelsG; }
    public void setAbusSexuelsG(Integer abusSexuelsG) { this.abusSexuelsG = abusSexuelsG; }
    public Integer getAbusSexuelsF() { return abusSexuelsF; }
    public void setAbusSexuelsF(Integer abusSexuelsF) { this.abusSexuelsF = abusSexuelsF; }
    public Integer getAutresViolencesG() { return autresViolencesG; }
    public void setAutresViolencesG(Integer autresViolencesG) { this.autresViolencesG = autresViolencesG; }
    public Integer getAutresViolencesF() { return autresViolencesF; }
    public void setAutresViolencesF(Integer autresViolencesF) { this.autresViolencesF = autresViolencesF; }
    public String getReunionsPvViolence() { return reunionsPvViolence; }
    public void setReunionsPvViolence(String reunionsPvViolence) { this.reunionsPvViolence = reunionsPvViolence; }
}
