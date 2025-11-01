package org.epstesige.models;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.*;
import org.hibernate.annotations.BatchSize;
import org.hibernate.annotations.Fetch;
import org.hibernate.annotations.FetchMode;
import org.epstesige.models.commun.*;
import org.epstesige.models.st_1.*;
import org.epstesige.models.st_2.*;
import org.epstesige.models.st_3.*;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "formulaires", uniqueConstraints = @UniqueConstraint(name = "uk_form_business", columnNames = {
        "etablissement_id", "idannee", "sousProvedId", "type" }))
@NamedEntityGraph(name = "FormSt.withAll", attributeNodes = {
        // Commun
        @NamedAttributeNode("informationsGenerale"),
        @NamedAttributeNode("localisationAdministrative"),
        @NamedAttributeNode("localisationScolaire"),
        @NamedAttributeNode("referenceJuridique"),
        @NamedAttributeNode("reglementVigueur"),
        @NamedAttributeNode("santeSexuelle"),
        @NamedAttributeNode("vihSida"),
        @NamedAttributeNode("violences"),
        @NamedAttributeNode("statistiquesEnseignants"),
        @NamedAttributeNode("educationEnvironnementale"),
        @NamedAttributeNode("sensibilisationAbus"),
        @NamedAttributeNode("infoPersonnel"),
        @NamedAttributeNode("celluleOrientation"),
        @NamedAttributeNode("personnel"),
        @NamedAttributeNode("inventaireBanc"),
        
                // ST1 (que OneToOne)
        @NamedAttributeNode("enseignantST1"),
        @NamedAttributeNode("infrastructureST1"),
        @NamedAttributeNode("effectifsParAgeST1"),
        @NamedAttributeNode("groupesSpecifiquesST1"),
        @NamedAttributeNode("locauxST1"),
        @NamedAttributeNode("manuelsEnfantsST1"),
        @NamedAttributeNode("personnelAdministratifST1"),
        @NamedAttributeNode("guidesEducateursST1"),

                // ST2 (que OneToOne)
        @NamedAttributeNode("classesAutoriseesEtOrganiseesST2"),
        @NamedAttributeNode("manuelsDisponiblesST2"),
        @NamedAttributeNode("guidesPedagogiquesDisponiblesST2"),
        @NamedAttributeNode("personnelAdministratifEtOuvrierST2"),
        @NamedAttributeNode("etatDesLocauxST2"),
        @NamedAttributeNode("etatDesLocauxSpecifiquesST2"),
        @NamedAttributeNode("environnementEtDeveloppementST2"),
        @NamedAttributeNode("resultatsENAFEPSanteST2"),
        @NamedAttributeNode("repartitionReleveST2"),
        @NamedAttributeNode("repartitionEnseignantsEligiblesST2"),
        @NamedAttributeNode("effectifsPreprimaireST2"),
        @NamedAttributeNode("effectifsPremiereST2"),
        @NamedAttributeNode("effectifsDeuxiemeST2"),
        @NamedAttributeNode("effectifsTroisiemeST2"),
        @NamedAttributeNode("effectifsQuatriemeST2"),
        @NamedAttributeNode("effectifsCinquiemeST2"),
        @NamedAttributeNode("effectifsSixiemeST2"),

                // ST3 (que OneToOne)
        @NamedAttributeNode("disponibiliteProgrammeNationalST3"),
        @NamedAttributeNode("documentationST3"),
        @NamedAttributeNode("dualInputSectionST3"),
        @NamedAttributeNode("formationST3"),
        @NamedAttributeNode("infrastructureActivitesST3"),
        @NamedAttributeNode("manuelDisponibleNiveauST3"),
        @NamedAttributeNode("nombreLocauxCaracteristiqueEtatMurST3"),
        @NamedAttributeNode("nombreLocauxCaracteristiqueEtatNatureToilletteST3"),
        @NamedAttributeNode("noteSectionST3"),
        @NamedAttributeNode("personnelEnseignantSexeQualificationST3"),
        @NamedAttributeNode("repartitionTempsFormationST3"),
        @NamedAttributeNode("reseauxEnvironnementST3"),
        @NamedAttributeNode("effectifEleveInscritSexeAnneeEtudeAgeRevoluST3"),
                @NamedAttributeNode("personnelAdministratifFonctionSexeST3")
        })
public class FormSt extends PanacheEntityBase {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    @Column(nullable = true)
    public String type;

    @Column(nullable = true)
    public String date;

    @Column(nullable = true)
    public String nomEtab;

    // @Column(nullable = true)
    // public Long etablissement_id;

    @Column(name = "identification_id")
    private Long identificationId;

    @Column(nullable = true)
    public Long idUtilisateur;

    @Column(nullable = true)
    public Long idannee;

    @Column(nullable = true)
    public Long sousProvedId;

    @Column(nullable = true)
    public Long provedId;

    @Column(nullable = true)
    public Long provinceId;

    @Column(nullable = false, columnDefinition = "boolean default false")
    public boolean validated = false;

    @Column(nullable = false, columnDefinition = "boolean default false")
    public boolean responded = false;

    @Column(nullable = true)
    public Long validatedBy;

    @Column(name = "created_at", nullable = false, updatable = false)
    public LocalDateTime createdAt;

    @Column(name = "updated_at", nullable = false)
    public LocalDateTime updatedAt;

    // Relations Commun (OneToOne)
    @OneToOne(mappedBy = "formSt", cascade = CascadeType.ALL)
    private InformationsGenerale informationsGenerale;

    @OneToOne(mappedBy = "formSt", cascade = CascadeType.ALL)
    private LocalisationAdministrative localisationAdministrative;

    @OneToOne(mappedBy = "formSt", cascade = CascadeType.ALL)
    private LocalisationScolaire localisationScolaire;

    @OneToOne(mappedBy = "formSt", cascade = CascadeType.ALL)
    private ReferenceJuridique referenceJuridique;

    @OneToOne(mappedBy = "formSt", cascade = CascadeType.ALL)
    private ReglementVigueur reglementVigueur;

    @OneToOne(mappedBy = "formSt", cascade = CascadeType.ALL)
    private SanteSexuelleReproductive santeSexuelle;

    @OneToOne(mappedBy = "formSt", cascade = CascadeType.ALL)
    private VihSida vihSida;

    public void touch() {
        this.updatedAt = LocalDateTime.now();
    }

    public void setResponded(boolean responded) {
        this.responded = responded;
    }

    public boolean isResponded() {
        return responded;
    }

    @OneToOne(mappedBy = "formSt", cascade = CascadeType.ALL)
    private Violences violences;

    @OneToOne(mappedBy = "formSt", cascade = CascadeType.ALL)
    private StatistiqueEnseignantsForme statistiquesEnseignants;

    @OneToOne(mappedBy = "formSt", cascade = CascadeType.ALL)
    private EducationEnvironnementale educationEnvironnementale;

    @OneToOne(mappedBy = "formSt", cascade = CascadeType.ALL)
    private SensibilisationContreAbus sensibilisationAbus;

    @OneToOne(mappedBy = "formSt", cascade = CascadeType.ALL)
    private InformationRelativePersonnel infoPersonnel;

    @OneToOne(mappedBy = "formSt", cascade = CascadeType.ALL)
    private CelluleOrientationFormation celluleOrientation;

    @OneToOne(mappedBy = "formSt", cascade = CascadeType.ALL)
    private PersonnelEnseignant personnel;

    @OneToOne(mappedBy = "formSt", cascade = CascadeType.ALL)
    private InventaireBanc inventaireBanc;

    // ST1 (OneToOne)
    @OneToOne(mappedBy = "formSt", cascade = CascadeType.ALL)
    private Enseignant enseignantST1;

    @OneToOne(mappedBy = "formSt", cascade = CascadeType.ALL)
    private Infrastructure infrastructureST1;

    @OneToOne(mappedBy = "formSt", cascade = CascadeType.ALL)
    private EffectifsParAge effectifsParAgeST1;

    @OneToOne(mappedBy = "formSt", cascade = CascadeType.ALL)
    private GroupesSpecifiques groupesSpecifiquesST1;

    @OneToOne(mappedBy = "formSt", cascade = CascadeType.ALL)
    private Locaux locauxST1;

    @OneToOne(mappedBy = "formSt", cascade = CascadeType.ALL)
    private ManuelsEnfants manuelsEnfantsST1;

    @OneToOne(mappedBy = "formSt", cascade = CascadeType.ALL)
    private PersonnelAdministratif personnelAdministratifST1;

    @OneToOne(mappedBy = "formSt", cascade = CascadeType.ALL)
    private GuidesEducateurs guidesEducateursST1;

    // ST2 (OneToOne)
    @OneToOne(mappedBy = "formSt", cascade = CascadeType.ALL)
    private ClassesAutoriseesEtOrganisees classesAutoriseesEtOrganiseesST2;

    @OneToOne(mappedBy = "formSt", cascade = CascadeType.ALL)
    private ManuelsDisponibles manuelsDisponiblesST2;

    @OneToOne(mappedBy = "formSt", cascade = CascadeType.ALL)
    private GuidesPedagogiquesDisponibles guidesPedagogiquesDisponiblesST2;

    @OneToOne(mappedBy = "formSt", cascade = CascadeType.ALL)
    private PersonnelAdministratifEtOuvrier personnelAdministratifEtOuvrierST2;

    @OneToOne(mappedBy = "formSt", cascade = CascadeType.ALL)
    private EtatDesLocaux etatDesLocauxST2;

    @OneToOne(mappedBy = "formSt", cascade = CascadeType.ALL)
    private EtatDesLocauxSpecifiques etatDesLocauxSpecifiquesST2;

    // ST2 (List - bag)
    @OneToMany(mappedBy = "formSt", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @BatchSize(size = 50)
    @Fetch(FetchMode.SUBSELECT)
    private List<EquipementsAteliersOuLaboratoires> equipementsAteliersOuLaboratoiresST2;

    @OneToMany(mappedBy = "formSt", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @BatchSize(size = 50)
    @Fetch(FetchMode.SUBSELECT)
    private List<RepartitionAffectationNiveau> repartitionAffectationNiveauST2;

    @OneToOne(mappedBy = "formSt", cascade = CascadeType.ALL)
    private EnvironnementEtDeveloppement environnementEtDeveloppementST2;

    @OneToOne(mappedBy = "formSt", cascade = CascadeType.ALL)
    private ResultatsENAFEPSante resultatsENAFEPSanteST2;

    @OneToOne(mappedBy = "formSt", cascade = CascadeType.ALL)
    private RepartitionReleve repartitionReleveST2;

    @OneToOne(mappedBy = "formSt", cascade = CascadeType.ALL)
    private RepartitionEnseignantsEligibles repartitionEnseignantsEligiblesST2;

    @OneToOne(mappedBy = "formSt", cascade = CascadeType.ALL)
    private EffectifsPreprimaire effectifsPreprimaireST2;

    @OneToOne(mappedBy = "formSt", cascade = CascadeType.ALL)
    private EffectifsPremiere effectifsPremiereST2;

    @OneToOne(mappedBy = "formSt", cascade = CascadeType.ALL)
    private EffectifsDeuxieme effectifsDeuxiemeST2;

    @OneToOne(mappedBy = "formSt", cascade = CascadeType.ALL)
    private EffectifsTroisieme effectifsTroisiemeST2;

    @OneToOne(mappedBy = "formSt", cascade = CascadeType.ALL)
    private EffectifsQuatrieme effectifsQuatriemeST2;

    @OneToOne(mappedBy = "formSt", cascade = CascadeType.ALL)
    private EffectifsCinquieme effectifsCinquiemeST2;

    @OneToOne(mappedBy = "formSt", cascade = CascadeType.ALL)
    private EffectifsSixieme effectifsSixiemeST2;

    // ST3 (OneToOne)
    @OneToOne(mappedBy = "formSt", cascade = CascadeType.ALL)
    private DisponibiliteProgrammeNational disponibiliteProgrammeNationalST3;

    @OneToOne(mappedBy = "formSt", cascade = CascadeType.ALL)
    private Documentation documentationST3;

    @OneToOne(mappedBy = "formSt", cascade = CascadeType.ALL)
    private DualInputSection dualInputSectionST3;

    // ST3 (List - bags)
    @OneToMany(mappedBy = "formSt", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @BatchSize(size = 50)
    @Fetch(FetchMode.SUBSELECT)
    private List<Eleve> elevesST3;

    @OneToMany(mappedBy = "formSt", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @BatchSize(size = 50)
    @Fetch(FetchMode.SUBSELECT)
    private List<EnregistrementEquipement> enregistrementEquipementsST3;

    @OneToMany(mappedBy = "formSt", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @BatchSize(size = 50)
    @Fetch(FetchMode.SUBSELECT)
    private List<EquipementExistant> equipementsExistantsST3;

    @OneToOne(mappedBy = "formSt", cascade = CascadeType.ALL)
    private Formation formationST3;

    @OneToOne(mappedBy = "formSt", cascade = CascadeType.ALL)
    private InfrastructureActivites infrastructureActivitesST3;

    @OneToOne(mappedBy = "formSt", cascade = CascadeType.ALL)
    private ManuelDisponibleNiveau manuelDisponibleNiveauST3;

    @OneToOne(mappedBy = "formSt", cascade = CascadeType.ALL)
    private NombreLocauxCaracteristiqueEtatMur nombreLocauxCaracteristiqueEtatMurST3;

    @OneToOne(mappedBy = "formSt", cascade = CascadeType.ALL)
    private EffectifEleveTypeEnseignement effectifEleveTypeEnseignementST3;

    @OneToOne(mappedBy = "formSt", cascade = CascadeType.ALL)
    private NombreLocauxCaracteristiqueEtatNatureToillette nombreLocauxCaracteristiqueEtatNatureToilletteST3;

    @OneToOne(mappedBy = "formSt", cascade = CascadeType.ALL)
    private NoteSection noteSectionST3;

    @OneToOne(mappedBy = "formSt", cascade = CascadeType.ALL)
    private PersonnelEnseignantSexeQualification personnelEnseignantSexeQualificationST3;

    @OneToOne(mappedBy = "formSt", cascade = CascadeType.ALL)
    private RepartitionTempsFormation repartitionTempsFormationST3;

    @OneToOne(mappedBy = "formSt", cascade = CascadeType.ALL)
    private ReseauxEnvironnement reseauxEnvironnementST3;

    @OneToMany(mappedBy = "formSt", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @BatchSize(size = 50)
    @Fetch(FetchMode.SUBSELECT)
    private List<ResultatExamenEtat> resultatsExamenEtatST3;

    @OneToMany(mappedBy = "formSt", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @BatchSize(size = 50)
    @Fetch(FetchMode.SUBSELECT)
    private List<ResultatJuryNational> resultatsJuryNationalST3;

    @OneToOne(mappedBy = "formSt", cascade = CascadeType.ALL)
    private EffectifEleveInscritSexeAnneeEtudeAgeRevolu effectifEleveInscritSexeAnneeEtudeAgeRevoluST3;

    @OneToOne(mappedBy = "formSt", cascade = CascadeType.ALL)
    private PersonnelAdministratifFonctionSexe personnelAdministratifFonctionSexeST3;

    @ManyToOne
    @JoinColumn(name = "etablissement_id", nullable = true)
    private Etablissement etablissement;

    // Hooks
    @PrePersist
    protected void onCreate() {
        LocalDateTime now = LocalDateTime.now();
        this.createdAt = now;
        this.updatedAt = now;
        this.responded = true; // Mettre responded à true lors de la création
    }

    @PreUpdate
    protected void onUpdate() {
        this.updatedAt = LocalDateTime.now();
        this.responded = true; // Mettre responded à true lors de la mise à jour
    }

    // Getters / Setters standard
    public Long getId() {
        return id;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getNomEtab() {
        return nomEtab;
    }

    public void setNomEtab(String nomEtab) {
        this.nomEtab = nomEtab;
    }

    @Transient
    public Long getEtablissementId() {
        return etablissement != null ? etablissement.getId() : null;
    }

    // Setter optionnel : affecte la relation à partir d’un id
    public void setEtablissementId(Long id) {
        if (id == null) {
            this.etablissement = null;
        } else {
            Etablissement e = new Etablissement();
            e.id = id; // si le champ est public ; sinon e.setId(id);
            this.etablissement = e; // JPA écrira etablissement_id via la relation
        }
    }


    public Long getIdUtilisateur() {
        return idUtilisateur;
    }

    public void setIdUtilisateur(Long idUtilisateur) {
        this.idUtilisateur = idUtilisateur;
    }

    public Long getIdannee() {
        return idannee;
    }

    public void setIdannee(Long idannee) {
        this.idannee = idannee;
    }

    public Long getSousProvedId() {
        return sousProvedId;
    }

    public void setSousProvedId(Long sousProvedId) {
        this.sousProvedId = sousProvedId;
    }

    public Long getProvedId() {
        return provedId;
    }

    public void setProvedId(Long provedId) {
        this.provedId = provedId;
    }

    public Long getProvinceId() {
        return provinceId;
    }

    public void setProvinceId(Long provinceId) {
        this.provinceId = provinceId;
    }

    public boolean isValidated() {
        return validated;
    }

    public void setValidated(boolean validated) {
        this.validated = validated;
    }

    public Long getValidatedBy() {
        return validatedBy;
    }

    public void setValidatedBy(Long validatedBy) {
        this.validatedBy = validatedBy;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public InformationsGenerale getInformationsGenerale() {
        return informationsGenerale;
    }

    public void setInformationsGenerale(InformationsGenerale informationsGenerale) {
        this.informationsGenerale = informationsGenerale;
    }

    public LocalisationAdministrative getLocalisationAdministrative() {
        return localisationAdministrative;
    }

    public void setLocalisationAdministrative(LocalisationAdministrative localisationAdministrative) {
        this.localisationAdministrative = localisationAdministrative;
    }

    public LocalisationScolaire getLocalisationScolaire() {
        return localisationScolaire;
    }

    public void setLocalisationScolaire(LocalisationScolaire localisationScolaire) {
        this.localisationScolaire = localisationScolaire;
    }

    public InventaireBanc getInventaireBanc() {
        return inventaireBanc;
    }

    public void setInventaireBanc(InventaireBanc inventaireBanc) {
        this.inventaireBanc = inventaireBanc;
    }

    public ReferenceJuridique getReferenceJuridique() {
        return referenceJuridique;
    }

    public void setReferenceJuridique(ReferenceJuridique referenceJuridique) {
        this.referenceJuridique = referenceJuridique;
    }

    public ReglementVigueur getReglementVigueur() {
        return reglementVigueur;
    }

    public void setReglementVigueur(ReglementVigueur reglementVigueur) {
        this.reglementVigueur = reglementVigueur;
    }

    public SanteSexuelleReproductive getSanteSexuelle() {
        return santeSexuelle;
    }

    public void setSanteSexuelle(SanteSexuelleReproductive santeSexuelle) {
        this.santeSexuelle = santeSexuelle;
    }

    public VihSida getVihSida() {
        return vihSida;
    }

    public void setVihSida(VihSida vihSida) {
        this.vihSida = vihSida;
    }

    public Violences getViolences() {
        return violences;
    }

    public void setViolences(Violences violences) {
        this.violences = violences;
    }

    public StatistiqueEnseignantsForme getStatistiquesEnseignants() {
        return statistiquesEnseignants;
    }

    public void setStatistiquesEnseignants(StatistiqueEnseignantsForme statistiquesEnseignants) {
        this.statistiquesEnseignants = statistiquesEnseignants;
    }

    public EducationEnvironnementale getEducationEnvironnementale() {
        return educationEnvironnementale;
    }

    public void setEducationEnvironnementale(EducationEnvironnementale educationEnvironnementale) {
        this.educationEnvironnementale = educationEnvironnementale;
    }

    public SensibilisationContreAbus getSensibilisationAbus() {
        return sensibilisationAbus;
    }

    public void setSensibilisationAbus(SensibilisationContreAbus sensibilisationAbus) {
        this.sensibilisationAbus = sensibilisationAbus;
    }

    public InformationRelativePersonnel getInfoPersonnel() {
        return infoPersonnel;
    }

    public void setInfoPersonnel(InformationRelativePersonnel infoPersonnel) {
        this.infoPersonnel = infoPersonnel;
    }

    public CelluleOrientationFormation getCelluleOrientation() {
        return celluleOrientation;
    }

    public void setCelluleOrientation(CelluleOrientationFormation celluleOrientation) {
        this.celluleOrientation = celluleOrientation;
    }

    public PersonnelEnseignant getPersonnel() {
        return personnel;
    }

    public void setPersonnel(PersonnelEnseignant personnel) {
        this.personnel = personnel;
    }

    public Enseignant getEnseignantST1() {
        return enseignantST1;
    }

    public void setEnseignantST1(Enseignant enseignantST1) {
        this.enseignantST1 = enseignantST1;
    }

    public Infrastructure getInfrastructureST1() {
        return infrastructureST1;
    }

    public void setInfrastructureST1(Infrastructure infrastructureST1) {
        this.infrastructureST1 = infrastructureST1;
    }

    public EffectifsParAge getEffectifsParAgeST1() {
        return effectifsParAgeST1;
    }

    public void setEffectifsParAgeST1(EffectifsParAge effectifsParAgeST1) {
        this.effectifsParAgeST1 = effectifsParAgeST1;
    }

    public GroupesSpecifiques getGroupesSpecifiquesST1() {
        return groupesSpecifiquesST1;
    }

    public void setGroupesSpecifiquesST1(GroupesSpecifiques groupesSpecifiquesST1) {
        this.groupesSpecifiquesST1 = groupesSpecifiquesST1;
    }

    public Locaux getLocauxST1() {
        return locauxST1;
    }

    public void setLocauxST1(Locaux locauxST1) {
        this.locauxST1 = locauxST1;
    }

    public ManuelsEnfants getManuelsEnfantsST1() {
        return manuelsEnfantsST1;
    }

    public void setManuelsEnfantsST1(ManuelsEnfants manuelsEnfantsST1) {
        this.manuelsEnfantsST1 = manuelsEnfantsST1;
    }

    public PersonnelAdministratif getPersonnelAdministratifST1() {
        return personnelAdministratifST1;
    }

    public void setPersonnelAdministratifST1(PersonnelAdministratif personnelAdministratifST1) {
        this.personnelAdministratifST1 = personnelAdministratifST1;
    }

    public GuidesEducateurs getGuidesEducateursST1() {
        return guidesEducateursST1;
    }

    public void setGuidesEducateursST1(GuidesEducateurs guidesEducateursST1) {
        this.guidesEducateursST1 = guidesEducateursST1;
    }

    public ClassesAutoriseesEtOrganisees getClassesAutoriseesEtOrganiseesST2() {
        return classesAutoriseesEtOrganiseesST2;
    }

    public void setClassesAutoriseesEtOrganiseesST2(ClassesAutoriseesEtOrganisees v) {
        this.classesAutoriseesEtOrganiseesST2 = v;
    }

    public ManuelsDisponibles getManuelsDisponiblesST2() {
        return manuelsDisponiblesST2;
    }

    public void setManuelsDisponiblesST2(ManuelsDisponibles v) {
        this.manuelsDisponiblesST2 = v;
    }

    public GuidesPedagogiquesDisponibles getGuidesPedagogiquesDisponiblesST2() {
        return guidesPedagogiquesDisponiblesST2;
    }

    public void setGuidesPedagogiquesDisponiblesST2(GuidesPedagogiquesDisponibles v) {
        this.guidesPedagogiquesDisponiblesST2 = v;
    }

    public PersonnelAdministratifEtOuvrier getPersonnelAdministratifEtOuvrierST2() {
        return personnelAdministratifEtOuvrierST2;
    }

    public void setPersonnelAdministratifEtOuvrierST2(PersonnelAdministratifEtOuvrier v) {
        this.personnelAdministratifEtOuvrierST2 = v;
    }

    public EtatDesLocaux getEtatDesLocauxST2() {
        return etatDesLocauxST2;
    }

    public void setEtatDesLocauxST2(EtatDesLocaux v) {
        this.etatDesLocauxST2 = v;
    }

    public EtatDesLocauxSpecifiques getEtatDesLocauxSpecifiquesST2() {
        return etatDesLocauxSpecifiquesST2;
    }

    public void setEtatDesLocauxSpecifiquesST2(EtatDesLocauxSpecifiques v) {
        this.etatDesLocauxSpecifiquesST2 = v;
    }

    public List<EquipementsAteliersOuLaboratoires> getEquipementsAteliersOuLaboratoiresST2() {
        return equipementsAteliersOuLaboratoiresST2;
    }

    public void setEquipementsAteliersOuLaboratoiresST2(List<EquipementsAteliersOuLaboratoires> v) {
        this.equipementsAteliersOuLaboratoiresST2 = v;
    }

    public EnvironnementEtDeveloppement getEnvironnementEtDeveloppementST2() {
        return environnementEtDeveloppementST2;
    }

    public void setEnvironnementEtDeveloppementST2(EnvironnementEtDeveloppement v) {
        this.environnementEtDeveloppementST2 = v;
    }

    public ResultatsENAFEPSante getResultatsENAFEPSanteST2() {
        return resultatsENAFEPSanteST2;
    }

    public void setResultatsENAFEPSanteST2(ResultatsENAFEPSante v) {
        this.resultatsENAFEPSanteST2 = v;
    }

    public RepartitionReleve getRepartitionReleveST2() {
        return repartitionReleveST2;
    }

    public void setRepartitionReleveST2(RepartitionReleve v) {
        this.repartitionReleveST2 = v;
    }

    public List<RepartitionAffectationNiveau> getRepartitionAffectationNiveauST2() {
        return repartitionAffectationNiveauST2;
    }

    public void setRepartitionAffectationNiveauST2(List<RepartitionAffectationNiveau> v) {
        this.repartitionAffectationNiveauST2 = v;
    }

    public RepartitionEnseignantsEligibles getRepartitionEnseignantsEligiblesST2() {
        return repartitionEnseignantsEligiblesST2;
    }

    public void setRepartitionEnseignantsEligiblesST2(RepartitionEnseignantsEligibles v) {
        this.repartitionEnseignantsEligiblesST2 = v;
    }

    public EffectifsPreprimaire getEffectifsPreprimaireST2() {
        return effectifsPreprimaireST2;
    }

    public void setEffectifsPreprimaireST2(EffectifsPreprimaire v) {
        this.effectifsPreprimaireST2 = v;
    }

    public EffectifsPremiere getEffectifsPremiereST2() {
        return effectifsPremiereST2;
    }

    public void setEffectifsPremiereST2(EffectifsPremiere v) {
        this.effectifsPremiereST2 = v;
    }

    public EffectifsDeuxieme getEffectifsDeuxiemeST2() {
        return effectifsDeuxiemeST2;
    }

    public void setEffectifsDeuxiemeST2(EffectifsDeuxieme v) {
        this.effectifsDeuxiemeST2 = v;
    }

    public EffectifsTroisieme getEffectifsTroisiemeST2() {
        return effectifsTroisiemeST2;
    }

    public void setEffectifsTroisiemeST2(EffectifsTroisieme v) {
        this.effectifsTroisiemeST2 = v;
    }

    public EffectifsQuatrieme getEffectifsQuatriemeST2() {
        return effectifsQuatriemeST2;
    }

    public void setEffectifsQuatriemeST2(EffectifsQuatrieme v) {
        this.effectifsQuatriemeST2 = v;
    }

    public EffectifsCinquieme getEffectifsCinquiemeST2() {
        return effectifsCinquiemeST2;
    }

    public void setEffectifsCinquiemeST2(EffectifsCinquieme v) {
        this.effectifsCinquiemeST2 = v;
    }

    public EffectifsSixieme getEffectifsSixiemeST2() {
        return effectifsSixiemeST2;
    }

    public void setEffectifsSixiemeST2(EffectifsSixieme v) {
        this.effectifsSixiemeST2 = v;
    }

    public DisponibiliteProgrammeNational getDisponibiliteProgrammeNationalST3() {
        return disponibiliteProgrammeNationalST3;
    }

    public void setDisponibiliteProgrammeNationalST3(DisponibiliteProgrammeNational v) {
        this.disponibiliteProgrammeNationalST3 = v;
    }

    public Documentation getDocumentationST3() {
        return documentationST3;
    }

    public void setDocumentationST3(Documentation v) {
        this.documentationST3 = v;
    }

    public DualInputSection getDualInputSectionST3() {
        return dualInputSectionST3;
    }

    public void setDualInputSectionST3(DualInputSection v) {
        this.dualInputSectionST3 = v;
    }

    public List<Eleve> getElevesST3() {
        return elevesST3;
    }

    public void setElevesST3(List<Eleve> v) {
        this.elevesST3 = v;
    }

    public List<EnregistrementEquipement> getEnregistrementEquipementsST3() {
        return enregistrementEquipementsST3;
    }

    public void setEnregistrementEquipementsST3(List<EnregistrementEquipement> v) {
        this.enregistrementEquipementsST3 = v;
    }

    public List<EquipementExistant> getEquipementsExistantsST3() {
        return equipementsExistantsST3;
    }

    public void setEquipementsExistantsST3(List<EquipementExistant> v) {
        this.equipementsExistantsST3 = v;
    }

    public Formation getFormationST3() {
        return formationST3;
    }

    public void setFormationST3(Formation v) {
        this.formationST3 = v;
    }

    public InfrastructureActivites getInfrastructureActivitesST3() {
        return infrastructureActivitesST3;
    }

    public void setInfrastructureActivitesST3(InfrastructureActivites v) {
        this.infrastructureActivitesST3 = v;
    }

    public ManuelDisponibleNiveau getManuelDisponibleNiveauST3() {
        return manuelDisponibleNiveauST3;
    }

    public void setManuelDisponibleNiveauST3(ManuelDisponibleNiveau v) {
        this.manuelDisponibleNiveauST3 = v;
    }

    public NombreLocauxCaracteristiqueEtatMur getNombreLocauxCaracteristiqueEtatMurST3() {
        return nombreLocauxCaracteristiqueEtatMurST3;
    }

    public void setNombreLocauxCaracteristiqueEtatMurST3(NombreLocauxCaracteristiqueEtatMur v) {
        this.nombreLocauxCaracteristiqueEtatMurST3 = v;
    }

    public void setEffectifEleveTypeEnseignementST3(EffectifEleveTypeEnseignement v) {
        this.effectifEleveTypeEnseignementST3 = v;
    }

    public NombreLocauxCaracteristiqueEtatNatureToillette getNombreLocauxCaracteristiqueEtatNatureToilletteST3() {
        return nombreLocauxCaracteristiqueEtatNatureToilletteST3;
    }

    public void setNombreLocauxCaracteristiqueEtatNatureToilletteST3(NombreLocauxCaracteristiqueEtatNatureToillette v) {
        this.nombreLocauxCaracteristiqueEtatNatureToilletteST3 = v;
    }

    public NoteSection getNoteSectionST3() {
        return noteSectionST3;
    }

    public void setNoteSectionST3(NoteSection v) {
        this.noteSectionST3 = v;
    }

    public PersonnelEnseignantSexeQualification getPersonnelEnseignantSexeQualificationST3() {
        return personnelEnseignantSexeQualificationST3;
    }

    public void setPersonnelEnseignantSexeQualificationST3(PersonnelEnseignantSexeQualification v) {
        this.personnelEnseignantSexeQualificationST3 = v;
    }

    public RepartitionTempsFormation getRepartitionTempsFormationST3() {
        return repartitionTempsFormationST3;
    }

    public void setRepartitionTempsFormationST3(RepartitionTempsFormation v) {
        this.repartitionTempsFormationST3 = v;
    }

    public ReseauxEnvironnement getReseauxEnvironnementST3() {
        return reseauxEnvironnementST3;
    }

    public void setReseauxEnvironnementST3(ReseauxEnvironnement v) {
        this.reseauxEnvironnementST3 = v;
    }

    public List<ResultatExamenEtat> getResultatsExamenEtatST3() {
        return resultatsExamenEtatST3;
    }

    public void setResultatsExamenEtatST3(List<ResultatExamenEtat> v) {
        this.resultatsExamenEtatST3 = v;
    }

    public List<ResultatJuryNational> getResultatsJuryNationalST3() {
        return resultatsJuryNationalST3;
    }

    public void setResultatsJuryNationalST3(List<ResultatJuryNational> v) {
        this.resultatsJuryNationalST3 = v;
    }

    public EffectifEleveInscritSexeAnneeEtudeAgeRevolu getEffectifEleveInscritSexeAnneeEtudeAgeRevoluST3() {
        return effectifEleveInscritSexeAnneeEtudeAgeRevoluST3;
    }

    public void setEffectifEleveInscritSexeAnneeEtudeAgeRevoluST3(EffectifEleveInscritSexeAnneeEtudeAgeRevolu v) {
        this.effectifEleveInscritSexeAnneeEtudeAgeRevoluST3 = v;
    }

    public PersonnelAdministratifFonctionSexe getPersonnelAdministratifFonctionSexeST3() {
        return personnelAdministratifFonctionSexeST3;
    }

    public void setPersonnelAdministratifFonctionSexeST3(PersonnelAdministratifFonctionSexe v) {
        this.personnelAdministratifFonctionSexeST3 = v;
    }

    public Etablissement getEtablissement() {
        return etablissement;
    }

    public void setEtablissement(Etablissement etablissement) {
        this.etablissement = etablissement;
    }
}
