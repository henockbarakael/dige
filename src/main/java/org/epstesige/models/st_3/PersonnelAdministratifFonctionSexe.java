package org.epstesige.models.st_3;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import org.epstesige.models.FormSt;
import org.epstesige.models.commun.Etablissement;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Getter
@Setter
@Table(name = "st3_personnel_administratif_fonction_sexe")

public class PersonnelAdministratifFonctionSexe {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "form_st_id", nullable = true)
    @JsonIgnore
    public FormSt formSt;

    @Column(name = "st_3_NombrePrefetEtudesH_MoinsD6")
    private Integer st3NombrePrefetEtudesHMoinsD6;

    @Column(name = "st_3_NombrePrefetEtudesF_MoinsD6")
    private Integer st3NombrePrefetEtudesFMoinsD6;

    @Column(name = "st_3_NombrePrefetEtudesH_P6")
    private Integer st3NombrePrefetEtudesHP6;

    @Column(name = "st_3_NombrePrefetEtudesF_P6")
    private Integer st3NombrePrefetEtudesFP6;

    @Column(name = "st_3_NombrePrefetEtudesH_D6")
    private Integer st3NombrePrefetEtudesHD6;

    @Column(name = "st_3_NombrePrefetEtudesF_D6")
    private Integer st3NombrePrefetEtudesFD6;

    @Column(name = "st_3_NombrePrefetEtudesH_A1")
    private Integer st3NombrePrefetEtudesHA1;

    @Column(name = "st_3_NombrePrefetEtudesF_A1")
    private Integer st3NombrePrefetEtudesFA1;

    @Column(name = "st_3_NombrePrefetEtudesH_G3")
    private Integer st3NombrePrefetEtudesHG3;

    @Column(name = "st_3_NombrePrefetEtudesF_G3")
    private Integer st3NombrePrefetEtudesFG3;

    @Column(name = "st_3_NombrePrefetEtudesH_L2")
    private Integer st3NombrePrefetEtudesHL2;

    @Column(name = "st_3_NombrePrefetEtudesF_L2")
    private Integer st3NombrePrefetEtudesFL2;

    @Column(name = "st_3_NombrePrefetEtudesH_L2A")
    private Integer st3NombrePrefetEtudesHL2A;

    @Column(name = "st_3_NombrePrefetEtudesF_L2A")
    private Integer st3NombrePrefetEtudesFL2A;

    @Column(name = "st_3_NombrePrefetEtudesH_LA")
    private Integer st3NombrePrefetEtudesHLA;

    @Column(name = "st_3_NombrePrefetEtudesF_LA")
    private Integer st3NombrePrefetEtudesFLA;

    @Column(name = "st_3_NombrePrefetEtudesH_IR")
    private Integer st3NombrePrefetEtudesHIR;

    @Column(name = "st_3_NombrePrefetEtudesF_IR")
    private Integer st3NombrePrefetEtudesFIR;

    @Column(name = "st_3_NombrePrefetEtudesH_DR")
    private Integer st3NombrePrefetEtudesHDR;

    @Column(name = "st_3_NombrePrefetEtudesF_DR")
    private Integer st3NombrePrefetEtudesFDR;

    @Column(name = "st_3_NombrePrefetEtudesH_Autres")
    private Integer st3NombrePrefetEtudesHAutres;

    @Column(name = "st_3_NombrePrefetEtudesF_Autres")
    private Integer st3NombrePrefetEtudesFAutres;

    @Column(name = "st_3_NombreDirecteurEtudesH_MoinsD6")
    private Integer st3NombreDirecteurEtudesHMoinsD6;

    @Column(name = "st_3_NombreDirecteurEtudesF_MoinsD6")
    private Integer st3NombreDirecteurEtudesFMoinsD6;

    @Column(name = "st_3_NombreDirecteurEtudesH_P6")
    private Integer st3NombreDirecteurEtudesHP6;

    @Column(name = "st_3_NombreDirecteurEtudesF_P6")
    private Integer st3NombreDirecteurEtudesFP6;

    @Column(name = "st_3_NombreDirecteurEtudesH_D6")
    private Integer st3NombreDirecteurEtudesHD6;

    @Column(name = "st_3_NombreDirecteurEtudesF_D6")
    private Integer st3NombreDirecteurEtudesFD6;

    @Column(name = "st_3_NombreDirecteurEtudesH_A1")
    private Integer st3NombreDirecteurEtudesHA1;

    @Column(name = "st_3_NombreDirecteurEtudesF_A1")
    private Integer st3NombreDirecteurEtudesFA1;

    @Column(name = "st_3_NombreDirecteurEtudesH_G3")
    private Integer st3NombreDirecteurEtudesHG3;

    @Column(name = "st_3_NombreDirecteurEtudesF_G3")
    private Integer st3NombreDirecteurEtudesFG3;

    @Column(name = "st_3_NombreDirecteurEtudesH_L2")
    private Integer st3NombreDirecteurEtudesHL2;

    @Column(name = "st_3_NombreDirecteurEtudesF_L2")
    private Integer st3NombreDirecteurEtudesFL2;

    @Column(name = "st_3_NombreDirecteurEtudesH_L2A")
    private Integer st3NombreDirecteurEtudesHL2A;

    @Column(name = "st_3_NombreDirecteurEtudesF_L2A")
    private Integer st3NombreDirecteurEtudesFL2A;

    @Column(name = "st_3_NombreDirecteurEtudesH_LA")
    private Integer st3NombreDirecteurEtudesHLA;

    @Column(name = "st_3_NombreDirecteurEtudesF_LA")
    private Integer st3NombreDirecteurEtudesFLA;

    @Column(name = "st_3_NombreDirecteurEtudesH_IR")
    private Integer st3NombreDirecteurEtudesHIR;

    @Column(name = "st_3_NombreDirecteurEtudesF_IR")
    private Integer st3NombreDirecteurEtudesFIR;

    @Column(name = "st_3_NombreDirecteurEtudesH_DR")
    private Integer st3NombreDirecteurEtudesHDR;

    @Column(name = "st_3_NombreDirecteurEtudesF_DR")
    private Integer st3NombreDirecteurEtudesFDR;

    @Column(name = "st_3_NombreDirecteurEtudesH_Autres")
    private Integer st3NombreDirecteurEtudesHAutres;

    @Column(name = "st_3_NombreDirecteurEtudesF_Autres")
    private Integer st3NombreDirecteurEtudesFAutres;

    @Column(name = "st_3_NombreDirecteurDisciplineH_MoinsD6")
    private Integer st3NombreDirecteurDisciplineHMoinsD6;

    @Column(name = "st_3_NombreDirecteurDisciplineF_MoinsD6")
    private Integer st3NombreDirecteurDisciplineFMoinsD6;

    @Column(name = "st_3_NombreDirecteurDisciplineH_P6")
    private Integer st3NombreDirecteurDisciplineHP6;

    @Column(name = "st_3_NombreDirecteurDisciplineF_P6")
    private Integer st3NombreDirecteurDisciplineFP6;

    @Column(name = "st_3_NombreDirecteurDisciplineH_D6")
    private Integer st3NombreDirecteurDisciplineHD6;

    @Column(name = "st_3_NombreDirecteurDisciplineF_D6")
    private Integer st3NombreDirecteurDisciplineFD6;

    @Column(name = "st_3_NombreDirecteurDisciplineH_A1")
    private Integer st3NombreDirecteurDisciplineHA1;

    @Column(name = "st_3_NombreDirecteurDisciplineF_A1")
    private Integer st3NombreDirecteurDisciplineFA1;

    @Column(name = "st_3_NombreDirecteurDisciplineH_G3")
    private Integer st3NombreDirecteurDisciplineHG3;

    @Column(name = "st_3_NombreDirecteurDisciplineF_G3")
    private Integer st3NombreDirecteurDisciplineFG3;

    @Column(name = "st_3_NombreDirecteurDisciplineH_L2")
    private Integer st3NombreDirecteurDisciplineHL2;

    @Column(name = "st_3_NombreDirecteurDisciplineF_L2")
    private Integer st3NombreDirecteurDisciplineFL2;

    @Column(name = "st_3_NombreDirecteurDisciplineH_L2A")
    private Integer st3NombreDirecteurDisciplineHL2A;

    @Column(name = "st_3_NombreDirecteurDisciplineF_L2A")
    private Integer st3NombreDirecteurDisciplineFL2A;

    @Column(name = "st_3_NombreDirecteurDisciplineH_LA")
    private Integer st3NombreDirecteurDisciplineHLA;

    @Column(name = "st_3_NombreDirecteurDisciplineF_LA")
    private Integer st3NombreDirecteurDisciplineFLA;

    @Column(name = "st_3_NombreDirecteurDisciplineH_IR")
    private Integer st3NombreDirecteurDisciplineHIR;

    @Column(name = "st_3_NombreDirecteurDisciplineF_IR")
    private Integer st3NombreDirecteurDisciplineFIR;

    @Column(name = "st_3_NombreDirecteurDisciplineH_DR")
    private Integer st3NombreDirecteurDisciplineHDR;

    @Column(name = "st_3_NombreDirecteurDisciplineF_DR")
    private Integer st3NombreDirecteurDisciplineFDR;

    @Column(name = "st_3_NombreDirecteurDisciplineH_Autres")
    private Integer st3NombreDirecteurDisciplineHAutres;

    @Column(name = "st_3_NombreDirecteurDisciplineF_Autres")
    private Integer st3NombreDirecteurDisciplineFAutres;

    @Column(name = "st_3_NombreConseillerPedagogiqueH_MoinsD6")
    private Integer st3NombreConseillerPedagogiqueHMoinsD6;

    @Column(name = "st_3_NombreConseillerPedagogiqueF_MoinsD6")
    private Integer st3NombreConseillerPedagogiqueFMoinsD6;

    @Column(name = "st_3_NombreConseillerPedagogiqueH_P6")
    private Integer st3NombreConseillerPedagogiqueHP6;

    @Column(name = "st_3_NombreConseillerPedagogiqueF_P6")
    private Integer st3NombreConseillerPedagogiqueFP6;

    @Column(name = "st_3_NombreConseillerPedagogiqueH_D6")
    private Integer st3NombreConseillerPedagogiqueHD6;

    @Column(name = "st_3_NombreConseillerPedagogiqueF_D6")
    private Integer st3NombreConseillerPedagogiqueFD6;

    @Column(name = "st_3_NombreConseillerPedagogiqueH_A1")
    private Integer st3NombreConseillerPedagogiqueHA1;

    @Column(name = "st_3_NombreConseillerPedagogiqueF_A1")
    private Integer st3NombreConseillerPedagogiqueFA1;

    @Column(name = "st_3_NombreConseillerPedagogiqueH_G3")
    private Integer st3NombreConseillerPedagogiqueHG3;

    @Column(name = "st_3_NombreConseillerPedagogiqueF_G3")
    private Integer st3NombreConseillerPedagogiqueFG3;

    @Column(name = "st_3_NombreConseillerPedagogiqueH_L2")
    private Integer st3NombreConseillerPedagogiqueHL2;

    @Column(name = "st_3_NombreConseillerPedagogiqueF_L2")
    private Integer st3NombreConseillerPedagogiqueFL2;

    @Column(name = "st_3_NombreConseillerPedagogiqueH_L2A")
    private Integer st3NombreConseillerPedagogiqueHL2A;

    @Column(name = "st_3_NombreConseillerPedagogiqueF_L2A")
    private Integer st3NombreConseillerPedagogiqueFL2A;

    @Column(name = "st_3_NombreConseillerPedagogiqueH_LA")
    private Integer st3NombreConseillerPedagogiqueHLA;

    @Column(name = "st_3_NombreConseillerPedagogiqueF_LA")
    private Integer st3NombreConseillerPedagogiqueFLA;

    @Column(name = "st_3_NombreConseillerPedagogiqueH_IR")
    private Integer st3NombreConseillerPedagogiqueHIR;

    @Column(name = "st_3_NombreConseillerPedagogiqueF_IR")
    private Integer st3NombreConseillerPedagogiqueFIR;

    @Column(name = "st_3_NombreConseillerPedagogiqueH_DR")
    private Integer st3NombreConseillerPedagogiqueHDR;

    @Column(name = "st_3_NombreConseillerPedagogiqueF_DR")
    private Integer st3NombreConseillerPedagogiqueFDR;

    @Column(name = "st_3_NombreConseillerPedagogiqueH_Autres")
    private Integer st3NombreConseillerPedagogiqueHAutres;

    @Column(name = "st_3_NombreConseillerPedagogiqueF_Autres")
    private Integer st3NombreConseillerPedagogiqueFAutres;

    @Column(name = "st_3_NombreSurveillantH_MoinsD6")
    private Integer st3NombreSurveillantHMoinsD6;

    @Column(name = "st_3_NombreSurveillantF_MoinsD6")
    private Integer st3NombreSurveillantFMoinsD6;

    @Column(name = "st_3_NombreSurveillantH_P6")
    private Integer st3NombreSurveillantHP6;

    @Column(name = "st_3_NombreSurveillantF_P6")
    private Integer st3NombreSurveillantFP6;

    @Column(name = "st_3_NombreSurveillantH_D6")
    private Integer st3NombreSurveillantHD6;

    @Column(name = "st_3_NombreSurveillantF_D6")
    private Integer st3NombreSurveillantFD6;

    @Column(name = "st_3_NombreSurveillantH_A1")
    private Integer st3NombreSurveillantHA1;

    @Column(name = "st_3_NombreSurveillantF_A1")
    private Integer st3NombreSurveillantFA1;

    @Column(name = "st_3_NombreSurveillantH_G3")
    private Integer st3NombreSurveillantHG3;

    @Column(name = "st_3_NombreSurveillantF_G3")
    private Integer st3NombreSurveillantFG3;

    @Column(name = "st_3_NombreSurveillantH_L2")
    private Integer st3NombreSurveillantHL2;

    @Column(name = "st_3_NombreSurveillantF_L2")
    private Integer st3NombreSurveillantFL2;

    @Column(name = "st_3_NombreSurveillantH_L2A")
    private Integer st3NombreSurveillantHL2A;

    @Column(name = "st_3_NombreSurveillantF_L2A")
    private Integer st3NombreSurveillantFL2A;

    @Column(name = "st_3_NombreSurveillantH_LA")
    private Integer st3NombreSurveillantHLA;

    @Column(name = "st_3_NombreSurveillantF_LA")
    private Integer st3NombreSurveillantFLA;

    @Column(name = "st_3_NombreSurveillantH_IR")
    private Integer st3NombreSurveillantHIR;

    @Column(name = "st_3_NombreSurveillantF_IR")
    private Integer st3NombreSurveillantFIR;

    @Column(name = "st_3_NombreSurveillantH_DR")
    private Integer st3NombreSurveillantHDR;

    @Column(name = "st_3_NombreSurveillantF_DR")
    private Integer st3NombreSurveillantFDR;

    @Column(name = "st_3_NombreSurveillantH_Autres")
    private Integer st3NombreSurveillantHAutres;

    @Column(name = "st_3_NombreSurveillantF_Autres")
    private Integer st3NombreSurveillantFAutres;

    @Column(name = "st_3_NombreOuvriersEtAutresH_MoinsD6")
    private Integer st3NombreOuvriersEtAutresHMoinsD6;

    @Column(name = "st_3_NombreOuvriersEtAutresF_MoinsD6")
    private Integer st3NombreOuvriersEtAutresFMoinsD6;

    @Column(name = "st_3_NombreOuvriersEtAutresH_P6")
    private Integer st3NombreOuvriersEtAutresHP6;

    @Column(name = "st_3_NombreOuvriersEtAutresF_P6")
    private Integer st3NombreOuvriersEtAutresFP6;

    @Column(name = "st_3_NombreOuvriersEtAutresH_D6")
    private Integer st3NombreOuvriersEtAutresHD6;

    @Column(name = "st_3_NombreOuvriersEtAutresF_D6")
    private Integer st3NombreOuvriersEtAutresFD6;

    @Column(name = "st_3_NombreOuvriersEtAutresH_A1")
    private Integer st3NombreOuvriersEtAutresHA1;

    @Column(name = "st_3_NombreOuvriersEtAutresF_A1")
    private Integer st3NombreOuvriersEtAutresFA1;

    @Column(name = "st_3_NombreOuvriersEtAutresH_G3")
    private Integer st3NombreOuvriersEtAutresHG3;

    @Column(name = "st_3_NombreOuvriersEtAutresF_G3")
    private Integer st3NombreOuvriersEtAutresFG3;

    @Column(name = "st_3_NombreOuvriersEtAutresH_L2")
    private Integer st3NombreOuvriersEtAutresHL2;

    @Column(name = "st_3_NombreOuvriersEtAutresF_L2")
    private Integer st3NombreOuvriersEtAutresFL2;

    @Column(name = "st_3_NombreOuvriersEtAutresH_L2A")
    private Integer st3NombreOuvriersEtAutresHL2A;

    @Column(name = "st_3_NombreOuvriersEtAutresF_L2A")
    private Integer st3NombreOuvriersEtAutresFL2A;

    @Column(name = "st_3_NombreOuvriersEtAutresH_LA")
    private Integer st3NombreOuvriersEtAutresHLA;

    @Column(name = "st_3_NombreOuvriersEtAutresF_LA")
    private Integer st3NombreOuvriersEtAutresFLA;

    @Column(name = "st_3_NombreOuvriersEtAutresH_IR")
    private Integer st3NombreOuvriersEtAutresHIR;

    @Column(name = "st_3_NombreOuvriersEtAutresF_IR")
    private Integer st3NombreOuvriersEtAutresFIR;

    @Column(name = "st_3_NombreOuvriersEtAutresH_DR")
    private Integer st3NombreOuvriersEtAutresHDR;

    @Column(name = "st_3_NombreOuvriersEtAutresF_DR")
    private Integer st3NombreOuvriersEtAutresFDR;

    @Column(name = "st_3_NombreOuvriersEtAutresH_Autres")
    private Integer st3NombreOuvriersEtAutresHAutres;

    @Column(name = "st_3_NombreOuvriersEtAutresF_Autres")
    private Integer st3NombreOuvriersEtAutresFAutres;

    // Getters and Setters

    public FormSt getFormSt() { return formSt; }
    public void setFormSt(FormSt formSt) { this.formSt = formSt; }
}