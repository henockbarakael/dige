package org.epstesige.mappers;

import java.util.ArrayList;

import org.epstesige.dto.FullFormResponse;
import org.epstesige.dto.FullFormResponseST1;
import org.epstesige.dto.FullFormResponseST2;
import org.epstesige.dto.FullFormResponseST3;
import org.epstesige.models.FormSt;
import org.epstesige.models.commun.CelluleOrientationFormation;
import org.epstesige.models.commun.EducationEnvironnementale;
import org.epstesige.models.commun.InformationRelativePersonnel;
import org.epstesige.models.commun.InformationsGenerale;
import org.epstesige.models.commun.InventaireBanc;
import org.epstesige.models.commun.LocalisationAdministrative;
import org.epstesige.models.commun.LocalisationScolaire;
import org.epstesige.models.commun.ReferenceJuridique;
import org.epstesige.models.commun.ReglementVigueur;
import org.epstesige.models.commun.SanteSexuelleReproductive;
import org.epstesige.models.commun.SensibilisationContreAbus;
import org.epstesige.models.commun.StatistiqueEnseignantsForme;
import org.epstesige.models.commun.VihSida;
import org.epstesige.models.commun.Violences;
import org.epstesige.models.st_1.EffectifsParAge;
import org.epstesige.models.st_1.Enseignant;
import org.epstesige.models.st_1.GroupesSpecifiques;
import org.epstesige.models.st_1.GuidesEducateurs;
import org.epstesige.models.st_1.Infrastructure;
import org.epstesige.models.st_1.Locaux;
import org.epstesige.models.st_1.ManuelsEnfants;
import org.epstesige.models.st_1.PersonnelAdministratif;
import org.epstesige.models.st_2.ClassesAutoriseesEtOrganisees;
import org.epstesige.models.st_2.EffectifsCinquieme;
import org.epstesige.models.st_2.EffectifsDeuxieme;
import org.epstesige.models.st_2.EffectifsPremiere;
import org.epstesige.models.st_2.EffectifsPreprimaire;
import org.epstesige.models.st_2.EffectifsQuatrieme;
import org.epstesige.models.st_2.EffectifsSixieme;
import org.epstesige.models.st_2.EffectifsTroisieme;
import org.epstesige.models.st_2.EnvironnementEtDeveloppement;
import org.epstesige.models.st_2.EtatDesLocaux;
import org.epstesige.models.st_2.EtatDesLocauxSpecifiques;
import org.epstesige.models.st_2.GuidesPedagogiquesDisponibles;
import org.epstesige.models.st_2.ManuelsDisponibles;
import org.epstesige.models.st_2.PersonnelAdministratifEtOuvrier;
import org.epstesige.models.st_2.RepartitionEnseignantsEligibles;
import org.epstesige.models.st_2.RepartitionReleve;
import org.epstesige.models.st_2.ResultatsENAFEPSante;
import org.epstesige.models.st_3.DisponibiliteProgrammeNational;
import org.epstesige.models.st_3.Documentation;
import org.epstesige.models.st_3.DualInputSection;
import org.epstesige.models.st_3.EffectifEleveInscritSexeAnneeEtudeAgeRevolu;
import org.epstesige.models.st_3.Formation;
import org.epstesige.models.st_3.InfrastructureActivites;
import org.epstesige.models.st_3.ManuelDisponibleNiveau;
import org.epstesige.models.st_3.NombreLocauxCaracteristiqueEtatMur;
import org.epstesige.models.st_3.NombreLocauxCaracteristiqueEtatNatureToillette;
import org.epstesige.models.st_3.NoteSection;
import org.epstesige.models.st_3.PersonnelAdministratifFonctionSexe;
import org.epstesige.models.st_3.PersonnelEnseignantSexeQualification;
import org.epstesige.models.st_3.RepartitionTempsFormation;
import org.epstesige.models.st_3.ReseauxEnvironnement;

public class FullFormMapper {


    public static FullFormResponseST1 toDtoST1(FormSt f) {
        var dto = new FullFormResponseST1();
        // Ajouter le bloc "form" avec les métadonnées
        FullFormResponse.FormMetadata formMetadata = new FullFormResponse.FormMetadata();
        formMetadata.setId(f.getId());
        formMetadata.setType(f.getType());
        formMetadata.setIdannee(f.getIdannee());
        formMetadata.setSousProvedId(f.getSousProvedId());
        formMetadata.setProvedId(f.getProvedId());
        formMetadata.setProvinceId(f.getProvinceId());
        formMetadata.setValidated(f.isValidated());
        formMetadata.setValidatedBy(f.getValidatedBy());
        formMetadata.setCreatedAt(f.getCreatedAt());
        formMetadata.setUpdatedAt(f.getUpdatedAt());
        formMetadata.setEtablissementId(f.getEtablissementId());
        formMetadata.setNomEtab(f.getNomEtab());
        dto.setFormMetadata(formMetadata);

        // Remplir les champs communs
        fillCommon(dto, f);

        dto.setEnseignantST1(f.getEnseignantST1() != null ? f.getEnseignantST1() : new Enseignant());
        dto.setInfrastructureST1(f.getInfrastructureST1() != null ? f.getInfrastructureST1() : new Infrastructure());
        dto.setEffectifsParAgeST1(
                f.getEffectifsParAgeST1() != null ? f.getEffectifsParAgeST1() : new EffectifsParAge());
        dto.setGroupesSpecifiquesST1(
                f.getGroupesSpecifiquesST1() != null ? f.getGroupesSpecifiquesST1() : new GroupesSpecifiques());
        dto.setLocauxST1(f.getLocauxST1() != null ? f.getLocauxST1() : new Locaux());
        dto.setManuelsEnfantsST1(f.getManuelsEnfantsST1() != null ? f.getManuelsEnfantsST1() : new ManuelsEnfants());
        dto.setPersonnelAdministratifST1(
                f.getPersonnelAdministratifST1() != null ? f.getPersonnelAdministratifST1()
                        : new PersonnelAdministratif());
        dto.setGuidesEducateursST1(
                f.getGuidesEducateursST1() != null ? f.getGuidesEducateursST1() : new GuidesEducateurs());
        return dto;
    }


    public static FullFormResponseST2 toDtoST2(FormSt f) {
        var dto = new FullFormResponseST2();

        FullFormResponse.FormMetadata formMetadata = new FullFormResponse.FormMetadata();
        formMetadata.setId(f.getId());
        formMetadata.setType(f.getType());
        formMetadata.setIdannee(f.getIdannee());
        formMetadata.setSousProvedId(f.getSousProvedId());
        formMetadata.setProvedId(f.getProvedId());
        formMetadata.setProvinceId(f.getProvinceId());
        formMetadata.setValidated(f.isValidated());
        formMetadata.setValidatedBy(f.getValidatedBy());
        formMetadata.setCreatedAt(f.getCreatedAt());
        formMetadata.setUpdatedAt(f.getUpdatedAt());
        formMetadata.setEtablissementId(f.getEtablissementId());
        formMetadata.setNomEtab(f.getNomEtab());
        dto.setFormMetadata(formMetadata);

        fillCommon(dto, f);

        // OneToOne
        dto.setClassesAutoriseesEtOrganiseesST2(
                f.getClassesAutoriseesEtOrganiseesST2() != null ? f.getClassesAutoriseesEtOrganiseesST2()
                        : new ClassesAutoriseesEtOrganisees());
        dto.setManuelsDisponiblesST2(
                f.getManuelsDisponiblesST2() != null ? f.getManuelsDisponiblesST2() : new ManuelsDisponibles());
        dto.setGuidesPedagogiquesDisponiblesST2(
                f.getGuidesPedagogiquesDisponiblesST2() != null ? f.getGuidesPedagogiquesDisponiblesST2()
                        : new GuidesPedagogiquesDisponibles());
        dto.setPersonnelAdministratifEtOuvrierST2(
                f.getPersonnelAdministratifEtOuvrierST2() != null ? f.getPersonnelAdministratifEtOuvrierST2()
                        : new PersonnelAdministratifEtOuvrier());
        dto.setEtatDesLocauxST2(f.getEtatDesLocauxST2() != null ? f.getEtatDesLocauxST2() : new EtatDesLocaux());
        dto.setEtatDesLocauxSpecifiquesST2(
                f.getEtatDesLocauxSpecifiquesST2() != null ? f.getEtatDesLocauxSpecifiquesST2()
                        : new EtatDesLocauxSpecifiques());
        dto.setEnvironnementEtDeveloppementST2(
                f.getEnvironnementEtDeveloppementST2() != null ? f.getEnvironnementEtDeveloppementST2()
                        : new EnvironnementEtDeveloppement());
        dto.setResultatsENAFEPSanteST2(
                f.getResultatsENAFEPSanteST2() != null ? f.getResultatsENAFEPSanteST2() : new ResultatsENAFEPSante());
        dto.setRepartitionReleveST2(
                f.getRepartitionReleveST2() != null ? f.getRepartitionReleveST2() : new RepartitionReleve());
        dto.setRepartitionEnseignantsEligiblesST2(
                f.getRepartitionEnseignantsEligiblesST2() != null ? f.getRepartitionEnseignantsEligiblesST2()
                        : new RepartitionEnseignantsEligibles());
        dto.setEffectifsPreprimaireST2(
                f.getEffectifsPreprimaireST2() != null ? f.getEffectifsPreprimaireST2() : new EffectifsPreprimaire());
        dto.setEffectifsPremiereST2(
                f.getEffectifsPremiereST2() != null ? f.getEffectifsPremiereST2() : new EffectifsPremiere());
        dto.setEffectifsDeuxiemeST2(
                f.getEffectifsDeuxiemeST2() != null ? f.getEffectifsDeuxiemeST2() : new EffectifsDeuxieme());
        dto.setEffectifsTroisiemeST2(
                f.getEffectifsTroisiemeST2() != null ? f.getEffectifsTroisiemeST2() : new EffectifsTroisieme());
        dto.setEffectifsQuatriemeST2(
                f.getEffectifsQuatriemeST2() != null ? f.getEffectifsQuatriemeST2() : new EffectifsQuatrieme());
        dto.setEffectifsCinquiemeST2(
                f.getEffectifsCinquiemeST2() != null ? f.getEffectifsCinquiemeST2() : new EffectifsCinquieme());
        dto.setEffectifsSixiemeST2(
                f.getEffectifsSixiemeST2() != null ? f.getEffectifsSixiemeST2() : new EffectifsSixieme());

        // OneToMany : forcer l'initialisation des listes si elles sont null
        if (f.getEquipementsAteliersOuLaboratoiresST2() == null) {
            f.setEquipementsAteliersOuLaboratoiresST2(new ArrayList<>());
        } else {
            f.getEquipementsAteliersOuLaboratoiresST2().size(); // Forcer l'initialisation
        }
        dto.setEquipementsAteliersOuLaboratoiresST2(f.getEquipementsAteliersOuLaboratoiresST2());

        if (f.getRepartitionAffectationNiveauST2() == null) {
            f.setRepartitionAffectationNiveauST2(new ArrayList<>());
        } else {
            f.getRepartitionAffectationNiveauST2().size(); // Forcer l'initialisation
        }
        dto.setRepartitionAffectationNiveauST2(f.getRepartitionAffectationNiveauST2());

        return dto;
    }


    public static FullFormResponseST3 toDtoST3(FormSt f) {
        var dto = new FullFormResponseST3();

        FullFormResponse.FormMetadata formMetadata = new FullFormResponse.FormMetadata();
        formMetadata.setId(f.getId());
        formMetadata.setType(f.getType());
        formMetadata.setIdannee(f.getIdannee());
        formMetadata.setSousProvedId(f.getSousProvedId());
        formMetadata.setProvedId(f.getProvedId());
        formMetadata.setProvinceId(f.getProvinceId());
        formMetadata.setValidated(f.isValidated());
        formMetadata.setValidatedBy(f.getValidatedBy());
        formMetadata.setCreatedAt(f.getCreatedAt());
        formMetadata.setUpdatedAt(f.getUpdatedAt());
        formMetadata.setEtablissementId(f.getEtablissementId());
        formMetadata.setNomEtab(f.getNomEtab());
        dto.setFormMetadata(formMetadata);

        fillCommon(dto, f);

        // OneToOne
        dto.setDisponibiliteProgrammeNationalST3(
                f.getDisponibiliteProgrammeNationalST3() != null ? f.getDisponibiliteProgrammeNationalST3()
                        : new DisponibiliteProgrammeNational());
        dto.setDocumentationST3(f.getDocumentationST3() != null ? f.getDocumentationST3() : new Documentation());
        dto.setDualInputSectionST3(
                f.getDualInputSectionST3() != null ? f.getDualInputSectionST3() : new DualInputSection());
        dto.setFormationST3(f.getFormationST3() != null ? f.getFormationST3() : new Formation());
        dto.setInfrastructureActivitesST3(f.getInfrastructureActivitesST3() != null ? f.getInfrastructureActivitesST3()
                : new InfrastructureActivites());
        dto.setManuelDisponibleNiveauST3(
                f.getManuelDisponibleNiveauST3() != null ? f.getManuelDisponibleNiveauST3()
                        : new ManuelDisponibleNiveau());
        dto.setNombreLocauxCaracteristiqueEtatMurST3(
                f.getNombreLocauxCaracteristiqueEtatMurST3() != null ? f.getNombreLocauxCaracteristiqueEtatMurST3()
                        : new NombreLocauxCaracteristiqueEtatMur());
        dto.setNombreLocauxCaracteristiqueEtatNatureToilletteST3(
                f.getNombreLocauxCaracteristiqueEtatNatureToilletteST3() != null
                        ? f.getNombreLocauxCaracteristiqueEtatNatureToilletteST3()
                        : new NombreLocauxCaracteristiqueEtatNatureToillette());
        dto.setNoteSectionST3(f.getNoteSectionST3() != null ? f.getNoteSectionST3() : new NoteSection());
        dto.setPersonnelEnseignantSexeQualificationST3(
                f.getPersonnelEnseignantSexeQualificationST3() != null ? f.getPersonnelEnseignantSexeQualificationST3()
                        : new PersonnelEnseignantSexeQualification());
        dto.setRepartitionTempsFormationST3(
                f.getRepartitionTempsFormationST3() != null ? f.getRepartitionTempsFormationST3()
                        : new RepartitionTempsFormation());
        dto.setReseauxEnvironnementST3(
                f.getReseauxEnvironnementST3() != null ? f.getReseauxEnvironnementST3() : new ReseauxEnvironnement());
        dto.setEffectifEleveInscritSexeAnneeEtudeAgeRevoluST3(
                f.getEffectifEleveInscritSexeAnneeEtudeAgeRevoluST3() != null
                        ? f.getEffectifEleveInscritSexeAnneeEtudeAgeRevoluST3()
                        : new EffectifEleveInscritSexeAnneeEtudeAgeRevolu());
        dto.setPersonnelAdministratifFonctionSexeST3(
                f.getPersonnelAdministratifFonctionSexeST3() != null ? f.getPersonnelAdministratifFonctionSexeST3()
                        : new PersonnelAdministratifFonctionSexe());

        // OneToMany : forcer l'initialisation des listes si elles sont null
        if (f.getElevesST3() == null) {
            f.setElevesST3(new ArrayList<>());
        } else {
            f.getElevesST3().size(); // Forcer l'initialisation
        }
        dto.setElevesST3(f.getElevesST3());

        if (f.getEnregistrementEquipementsST3() == null) {
            f.setEnregistrementEquipementsST3(new ArrayList<>());
        } else {
            f.getEnregistrementEquipementsST3().size(); // Forcer l'initialisation
        }
        dto.setEnregistrementEquipementsST3(f.getEnregistrementEquipementsST3());

        if (f.getEquipementsExistantsST3() == null) {
            f.setEquipementsExistantsST3(new ArrayList<>());
        } else {
            f.getEquipementsExistantsST3().size(); // Forcer l'initialisation
        }
        dto.setEquipementsExistantsST3(f.getEquipementsExistantsST3());

        if (f.getResultatsExamenEtatST3() == null) {
            f.setResultatsExamenEtatST3(new ArrayList<>());
        } else {
            f.getResultatsExamenEtatST3().size(); // Forcer l'initialisation
        }
        dto.setResultatsExamenEtatST3(f.getResultatsExamenEtatST3());

        if (f.getResultatsJuryNationalST3() == null) {
            f.setResultatsJuryNationalST3(new ArrayList<>());
        } else {
            f.getResultatsJuryNationalST3().size(); // Forcer l'initialisation
        }
        dto.setResultatsJuryNationalST3(f.getResultatsJuryNationalST3());

        return dto;
    }


    private static void fillCommon(FullFormResponse t, FormSt f) {

        // Si une relation est null, instancier un objet vide
        t.setInformationsGenerales(
                f.getInformationsGenerale() != null ? f.getInformationsGenerale() : new InformationsGenerale());
        t.setLocalisationAdministrative(f.getLocalisationAdministrative() != null ? f.getLocalisationAdministrative()
                : new LocalisationAdministrative());
        t.setLocalisationScolaire(
                f.getLocalisationScolaire() != null ? f.getLocalisationScolaire() : new LocalisationScolaire());
        t.setReferenceJuridique(
                f.getReferenceJuridique() != null ? f.getReferenceJuridique() : new ReferenceJuridique());
        t.setReglementVigueur(f.getReglementVigueur() != null ? f.getReglementVigueur() : new ReglementVigueur());
        t.setSanteSexuelle(f.getSanteSexuelle() != null ? f.getSanteSexuelle() : new SanteSexuelleReproductive());
        t.setVihSida(f.getVihSida() != null ? f.getVihSida() : new VihSida());
        t.setViolences(f.getViolences() != null ? f.getViolences() : new Violences());
        t.setStatistiquesEnseignants(f.getStatistiquesEnseignants() != null ? f.getStatistiquesEnseignants()
                : new StatistiqueEnseignantsForme());
        t.setEducationEnvironnementale(f.getEducationEnvironnementale() != null ? f.getEducationEnvironnementale()
                : new EducationEnvironnementale());
        t.setSensibilisationAbus(
                f.getSensibilisationAbus() != null ? f.getSensibilisationAbus() : new SensibilisationContreAbus());
        t.setInfoPersonnel(f.getInfoPersonnel() != null ? f.getInfoPersonnel() : new InformationRelativePersonnel());
        t.setCelluleOrientation(
                f.getCelluleOrientation() != null ? f.getCelluleOrientation() : new CelluleOrientationFormation());
        t.setInventaireBanc(f.getInventaireBanc() != null ? f.getInventaireBanc() : new InventaireBanc());
    }


}
