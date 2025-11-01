package org.epstesige.dto;

import org.epstesige.models.st_1.*;

public class FullFormResponseST1 extends FullFormResponse {
    private FormMetadata formMetadata;
    private Enseignant enseignantST1;
    private Infrastructure infrastructureST1;
    private EffectifsParAge effectifsParAgeST1;
    private GroupesSpecifiques groupesSpecifiquesST1;
    private Locaux locauxST1;
    private ManuelsEnfants manuelsEnfantsST1;
    private PersonnelAdministratif personnelAdministratifST1;
    private GuidesEducateurs guidesEducateursST1;


    // Getters et Setters
    public FormMetadata getFormMetadata() { // Renommé
        return formMetadata;
    }

    public void setFormMetadata(FormMetadata formMetadata) { // Renommé
        this.formMetadata = formMetadata;
    }
    public Enseignant getEnseignantST1() { return enseignantST1; }
    public void setEnseignantST1(Enseignant enseignantST1) { this.enseignantST1 = enseignantST1; }

    public Infrastructure getInfrastructureST1() { return infrastructureST1; }
    public void setInfrastructureST1(Infrastructure infrastructureST1) { this.infrastructureST1 = infrastructureST1; }

    public EffectifsParAge getEffectifsParAgeST1() { return effectifsParAgeST1; }
    public void setEffectifsParAgeST1(EffectifsParAge effectifsParAgeST1) { this.effectifsParAgeST1 = effectifsParAgeST1; }

    public GroupesSpecifiques getGroupesSpecifiquesST1() { return groupesSpecifiquesST1; }
    public void setGroupesSpecifiquesST1(GroupesSpecifiques groupesSpecifiquesST1) { this.groupesSpecifiquesST1 = groupesSpecifiquesST1; }

    public Locaux getLocauxST1() { return locauxST1; }
    public void setLocauxST1(Locaux locauxST1) { this.locauxST1 = locauxST1; }

    public ManuelsEnfants getManuelsEnfantsST1() { return manuelsEnfantsST1; }
    public void setManuelsEnfantsST1(ManuelsEnfants manuelsEnfantsST1) { this.manuelsEnfantsST1 = manuelsEnfantsST1; }

    public PersonnelAdministratif getPersonnelAdministratifST1() { return personnelAdministratifST1; }
    public void setPersonnelAdministratifST1(PersonnelAdministratif personnelAdministratifST1) { this.personnelAdministratifST1 = personnelAdministratifST1; }

    public GuidesEducateurs getGuidesEducateursST1() { return guidesEducateursST1; }
    public void setGuidesEducateursST1(GuidesEducateurs guidesEducateursST1) { this.guidesEducateursST1 = guidesEducateursST1; }
}
