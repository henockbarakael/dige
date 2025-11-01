package org.epstesige.models.st_2;

import org.epstesige.models.FormSt;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import com.fasterxml.jackson.annotation.JsonIgnore;


@Entity
@Getter
@Setter
@Table(name = "st2_classes_autorisees_et_organisees")
public class ClassesAutoriseesEtOrganisees {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "form_st_id", nullable = true)
    @JsonIgnore
    public FormSt formSt;

    @Column(name = "st2_nombre_classes_autorise_0")
    private String nombreClassesAutorise0;

    @Column(name = "st2_nombre_classes_organise_0")
    private String nombreClassesOrganise0;

    @Column(name = "st2_nombre_classes_autorise_1")
    private String nombreClassesAutorise1;

    @Column(name = "st2_nombre_classes_organise_1")
    private String nombreClassesOrganise1;

    @Column(name = "st2_nombre_classes_autorise_2")
    private String nombreClassesAutorise2;

    @Column(name = "st2_nombre_classes_organise_2")
    private String nombreClassesOrganise2;

    @Column(name = "st2_nombre_classes_autorise_3")
    private String nombreClassesAutorise3;

    @Column(name = "st2_nombre_classes_organise_3")
    private String nombreClassesOrganise3;

    @Column(name = "st2_nombre_classes_autorise_4")
    private String nombreClassesAutorise4;

    @Column(name = "st2_nombre_classes_organise_4")
    private String nombreClassesOrganise4;

    @Column(name = "st2_nombre_classes_autorise_5")
    private String nombreClassesAutorise5;

    @Column(name = "st2_nombre_classes_organise_5")
    private String nombreClassesOrganise5;

    @Column(name = "st2_nombre_classes_autorise_6")
    private String nombreClassesAutorise6;

    @Column(name = "st2_nombre_classes_organise_6")
    private String nombreClassesOrganise6;

    // Getters et Setters
    public FormSt getFormSt() { return formSt; }
    public void setFormSt(FormSt formSt) { this.formSt = formSt; }
}
