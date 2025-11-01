package org.epstesige.models.st_2;

import org.epstesige.models.FormSt;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "st2_repartition_releve")
public class RepartitionReleve {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JsonIgnore
    @JoinColumn(name = "form_st_id")
    private FormSt formSt;

    private String releveD4F;
    private String releveD4H;
    private String releveD6F;
    private String releveD6H;
    private String releveP6F;
    private String releveP6H;
    private String relevePred4F;
    private String relevePred4H;
    private String releveAutresF;
    private String releveAutresH;

    public FormSt getFormSt() { return formSt; }
    public void setFormSt(FormSt formSt) { this.formSt = formSt; }
}
