package org.epstesige.models.commun;

import org.epstesige.models.FormSt;
import org.epstesige.models.Identification;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name = "localisation_scolaire")
public class LocalisationScolaire {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "form_st_id", nullable = false, unique = true)
    @JsonIgnore
    private FormSt formSt;

    // @ManyToOne
    // @JoinColumn(name = "identification_id", nullable = true)
    // private Identification identification;

    @Column(name = "latitude")
    private String latitude;

    @Column(name = "longitude")
    private String longitude;

    @Column(name = "altitude")
    private String altitude;

    @Column(name = "centre_regroupement")
    private String centreRegroupement;

    @Column(name = "milieu")
    private String milieu;

    public FormSt getFormSt() { return formSt; }
    public void setFormSt(FormSt formSt) { this.formSt = formSt; }
    public String getLatitude() { return latitude; }
    public void setLatitude(String latitude) { this.latitude = latitude; }
    public String getLongitude() { return longitude; }
    public void setLongitude(String longitude) { this.longitude = longitude; }
    public String getAltitude() { return altitude; }
    public void setAltitude(String altitude) { this.altitude = altitude; }
    public String getCentreRegroupement() { return centreRegroupement; }
    public void setCentreRegroupement(String centreRegroupement) { this.centreRegroupement = centreRegroupement; }
    public String getMilieu() { return milieu; }
    public void setMilieu(String milieu) { this.milieu = milieu; }
    // public Identification getIdentification() {
    // return identification;
    // }

    public Long getId() {
        return id;
    }

    // public void setIdentification(Identification identification) {
    // this.identification = identification;
    // }

}
