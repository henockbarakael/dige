package org.epstesige.models.st_1;

import org.epstesige.models.FormSt;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name = "st1_personnel_administratif")
public class PersonnelAdministratif {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "form_st_id", nullable = true)
    @JsonIgnore
    public FormSt formSt;

    @Column(name = "d4_directeur_h")
    private String d4DirecteurH;

    @Column(name = "d4_directeur_f")
    private String d4DirecteurF;

    @Column(name = "d4_directeur_adjoint_h")
    private String d4DirecteurAdjointH;

    @Column(name = "d4_directeur_adjoint_f")
    private String d4DirecteurAdjointF;

    @Column(name = "d4_surveillant_h")
    private String d4SurveillantH;

    @Column(name = "d4_surveillant_f")
    private String d4SurveillantF;

    @Column(name = "d4_ouvrier_h")
    private String d4OuvrierH;

    @Column(name = "d4_ouvrier_f")
    private String d4OuvrierF;

    @Column(name = "em_directeur_h")
    private String emDirecteurH;

    @Column(name = "em_directeur_f")
    private String emDirecteurF;

    @Column(name = "em_directeur_adjoint_h")
    private String emDirecteurAdjointH;

    @Column(name = "em_directeur_adjoint_f")
    private String emDirecteurAdjointF;

    @Column(name = "em_surveillant_h")
    private String emSurveillantH;

    @Column(name = "em_surveillant_f")
    private String emSurveillantF;

    @Column(name = "em_ouvrier_h")
    private String emOuvrierH;

    @Column(name = "em_ouvrier_f")
    private String emOuvrierF;

    @Column(name = "p6_directeur_h")
    private String p6DirecteurH;

    @Column(name = "p6_directeur_f")
    private String p6DirecteurF;

    @Column(name = "p6_directeur_adjoint_h")
    private String p6DirecteurAdjointH;

    @Column(name = "p6_directeur_adjoint_f")
    private String p6DirecteurAdjointF;

    @Column(name = "p6_surveillant_h")
    private String p6SurveillantH;

    @Column(name = "p6_surveillant_f")
    private String p6SurveillantF;

    @Column(name = "p6_ouvrier_h")
    private String p6OuvrierH;

    @Column(name = "p6_ouvrier_f")
    private String p6OuvrierF;

    @Column(name = "d6_directeur_h")
    private String d6DirecteurH;

    @Column(name = "d6_directeur_f")
    private String d6DirecteurF;

    @Column(name = "d6_directeur_adjoint_h")
    private String d6DirecteurAdjointH;

    @Column(name = "d6_directeur_adjoint_f")
    private String d6DirecteurAdjointF;

    @Column(name = "d6_surveillant_h")
    private String d6SurveillantH;

    @Column(name = "d6_surveillant_f")
    private String d6SurveillantF;

    @Column(name = "d6_ouvrier_h")
    private String d6OuvrierH;

    @Column(name = "d6_ouvrier_f")
    private String d6OuvrierF;

    @Column(name = "autres_directeur_h")
    private String autresDirecteurH;

    @Column(name = "autres_directeur_f")
    private String autresDirecteurF;

    @Column(name = "autres_directeur_adjoint_h")
    private String autresDirecteurAdjointH;

    @Column(name = "autres_directeur_adjoint_f")
    private String autresDirecteurAdjointF;

    @Column(name = "autres_surveillant_h")
    private String autresSurveillantH;

    @Column(name = "autres_surveillant_f")
    private String autresSurveillantF;

    @Column(name = "autres_ouvrier_h")
    private String autresOuvrierH;

    @Column(name = "autres_ouvrier_f")
    private String autresOuvrierF;

    public FormSt getFormSt() { return formSt; }
    public void setFormSt(FormSt formSt) { this.formSt = formSt; }

    public String getD4DirecteurH() {
        return d4DirecteurH;
    }

    public void setD4DirecteurH(String d4DirecteurH) {
        this.d4DirecteurH = d4DirecteurH;
    }

    public String getD4DirecteurF() {
        return d4DirecteurF;
    }

    public void setD4DirecteurF(String d4DirecteurF) {
        this.d4DirecteurF = d4DirecteurF;
    }

    public String getD4DirecteurAdjointH() {
        return d4DirecteurAdjointH;
    }

    public void setD4DirecteurAdjointH(String d4DirecteurAdjointH) {
        this.d4DirecteurAdjointH = d4DirecteurAdjointH;
    }

    public String getD4DirecteurAdjointF() {
        return d4DirecteurAdjointF;
    }

    public void setD4DirecteurAdjointF(String d4DirecteurAdjointF) {
        this.d4DirecteurAdjointF = d4DirecteurAdjointF;
    }

    public String getD4SurveillantH() {
        return d4SurveillantH;
    }

    public void setD4SurveillantH(String d4SurveillantH) {
        this.d4SurveillantH = d4SurveillantH;
    }

    public String getD4SurveillantF() {
        return d4SurveillantF;
    }

    public void setD4SurveillantF(String d4SurveillantF) {
        this.d4SurveillantF = d4SurveillantF;
    }

    public String getD4OuvrierH() {
        return d4OuvrierH;
    }

    public void setD4OuvrierH(String d4OuvrierH) {
        this.d4OuvrierH = d4OuvrierH;
    }

    public String getD4OuvrierF() {
        return d4OuvrierF;
    }

    public void setD4OuvrierF(String d4OuvrierF) {
        this.d4OuvrierF = d4OuvrierF;
    }

    public String getEmDirecteurH() {
        return emDirecteurH;
    }

    public void setEmDirecteurH(String emDirecteurH) {
        this.emDirecteurH = emDirecteurH;
    }

    public String getEmDirecteurF() {
        return emDirecteurF;
    }

    public void setEmDirecteurF(String emDirecteurF) {
        this.emDirecteurF = emDirecteurF;
    }

    public String getEmDirecteurAdjointH() {
        return emDirecteurAdjointH;
    }

    public void setEmDirecteurAdjointH(String emDirecteurAdjointH) {
        this.emDirecteurAdjointH = emDirecteurAdjointH;
    }

    public String getEmDirecteurAdjointF() {
        return emDirecteurAdjointF;
    }

    public void setEmDirecteurAdjointF(String emDirecteurAdjointF) {
        this.emDirecteurAdjointF = emDirecteurAdjointF;
    }

    public String getEmSurveillantH() {
        return emSurveillantH;
    }

    public void setEmSurveillantH(String emSurveillantH) {
        this.emSurveillantH = emSurveillantH;
    }

    public String getEmSurveillantF() {
        return emSurveillantF;
    }

    public void setEmSurveillantF(String emSurveillantF) {
        this.emSurveillantF = emSurveillantF;
    }

    public String getEmOuvrierH() {
        return emOuvrierH;
    }

    public void setEmOuvrierH(String emOuvrierH) {
        this.emOuvrierH = emOuvrierH;
    }

    public String getEmOuvrierF() {
        return emOuvrierF;
    }

    public void setEmOuvrierF(String emOuvrierF) {
        this.emOuvrierF = emOuvrierF;
    }

    public String getP6DirecteurH() {
        return p6DirecteurH;
    }

    public void setP6DirecteurH(String p6DirecteurH) {
        this.p6DirecteurH = p6DirecteurH;
    }

    public String getP6DirecteurF() {
        return p6DirecteurF;
    }

    public void setP6DirecteurF(String p6DirecteurF) {
        this.p6DirecteurF = p6DirecteurF;
    }

    public String getP6DirecteurAdjointH() {
        return p6DirecteurAdjointH;
    }

    public void setP6DirecteurAdjointH(String p6DirecteurAdjointH) {
        this.p6DirecteurAdjointH = p6DirecteurAdjointH;
    }

    public String getP6DirecteurAdjointF() {
        return p6DirecteurAdjointF;
    }

    public void setP6DirecteurAdjointF(String p6DirecteurAdjointF) {
        this.p6DirecteurAdjointF = p6DirecteurAdjointF;
    }

    public String getP6SurveillantH() {
        return p6SurveillantH;
    }

    public void setP6SurveillantH(String p6SurveillantH) {
        this.p6SurveillantH = p6SurveillantH;
    }

    public String getP6SurveillantF() {
        return p6SurveillantF;
    }

    public void setP6SurveillantF(String p6SurveillantF) {
        this.p6SurveillantF = p6SurveillantF;
    }

    public String getP6OuvrierH() {
        return p6OuvrierH;
    }

    public void setP6OuvrierH(String p6OuvrierH) {
        this.p6OuvrierH = p6OuvrierH;
    }

    public String getP6OuvrierF() {
        return p6OuvrierF;
    }

    public void setP6OuvrierF(String p6OuvrierF) {
        this.p6OuvrierF = p6OuvrierF;
    }

    public String getD6DirecteurH() {
        return d6DirecteurH;
    }

    public void setD6DirecteurH(String d6DirecteurH) {
        this.d6DirecteurH = d6DirecteurH;
    }

    public String getD6DirecteurF() {
        return d6DirecteurF;
    }

    public void setD6DirecteurF(String d6DirecteurF) {
        this.d6DirecteurF = d6DirecteurF;
    }

    public String getD6DirecteurAdjointH() {
        return d6DirecteurAdjointH;
    }

    public void setD6DirecteurAdjointH(String d6DirecteurAdjointH) {
        this.d6DirecteurAdjointH = d6DirecteurAdjointH;
    }

    public String getD6DirecteurAdjointF() {
        return d6DirecteurAdjointF;
    }

    public void setD6DirecteurAdjointF(String d6DirecteurAdjointF) {
        this.d6DirecteurAdjointF = d6DirecteurAdjointF;
    }

    public String getD6SurveillantH() {
        return d6SurveillantH;
    }

    public void setD6SurveillantH(String d6SurveillantH) {
        this.d6SurveillantH = d6SurveillantH;
    }

    public String getD6SurveillantF() {
        return d6SurveillantF;
    }

    public void setD6SurveillantF(String d6SurveillantF) {
        this.d6SurveillantF = d6SurveillantF;
    }

    public String getD6OuvrierH() {
        return d6OuvrierH;
    }

    public void setD6OuvrierH(String d6OuvrierH) {
        this.d6OuvrierH = d6OuvrierH;
    }

    public String getD6OuvrierF() {
        return d6OuvrierF;
    }

    public void setD6OuvrierF(String d6OuvrierF) {
        this.d6OuvrierF = d6OuvrierF;
    }

    public String getAutresDirecteurH() {
        return autresDirecteurH;
    }

    public void setAutresDirecteurH(String autresDirecteurH) {
        this.autresDirecteurH = autresDirecteurH;
    }

    public String getAutresDirecteurF() {
        return autresDirecteurF;
    }

    public void setAutresDirecteurF(String autresDirecteurF) {
        this.autresDirecteurF = autresDirecteurF;
    }

    public String getAutresDirecteurAdjointH() {
        return autresDirecteurAdjointH;
    }

    public void setAutresDirecteurAdjointH(String autresDirecteurAdjointH) {
        this.autresDirecteurAdjointH = autresDirecteurAdjointH;
    }

    public String getAutresDirecteurAdjointF() {
        return autresDirecteurAdjointF;
    }

    public void setAutresDirecteurAdjointF(String autresDirecteurAdjointF) {
        this.autresDirecteurAdjointF = autresDirecteurAdjointF;
    }

    public String getAutresSurveillantH() {
        return autresSurveillantH;
    }

    public void setAutresSurveillantH(String autresSurveillantH) {
        this.autresSurveillantH = autresSurveillantH;
    }

    public String getAutresSurveillantF() {
        return autresSurveillantF;
    }

    public void setAutresSurveillantF(String autresSurveillantF) {
        this.autresSurveillantF = autresSurveillantF;
    }

    public String getAutresOuvrierH() {
        return autresOuvrierH;
    }

    public void setAutresOuvrierH(String autresOuvrierH) {
        this.autresOuvrierH = autresOuvrierH;
    }

    public String getAutresOuvrierF() {
        return autresOuvrierF;
    }

    public void setAutresOuvrierF(String autresOuvrierF) {
        this.autresOuvrierF = autresOuvrierF;
    }


}
