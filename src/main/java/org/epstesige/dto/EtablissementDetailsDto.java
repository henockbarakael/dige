package org.epstesige.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.epstesige.models.FormSt;
import org.epstesige.models.commun.Etablissement;
import org.epstesige.models.commun.InformationsGenerale;
import org.epstesige.models.commun.LocalisationAdministrative;
import org.epstesige.models.commun.LocalisationScolaire;
import org.epstesige.models.commun.ReferenceJuridique;
import org.epstesige.models.commun.ReglementVigueur;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class EtablissementDetailsDto {

    public Long id;
    public String nomEtablissement;
    public String adresseEtablissement;
    public String telephoneEtablissement;

    public Long anneeId;
    public Long provinceId;
    public Long provedId;
    public Long sousProvedId;

    // Données liées via FormSt
    public InformationsGenerale informationsGenerale;
    public LocalisationAdministrative localisationAdministrative;
    public LocalisationScolaire localisationScolaire;
    public ReferenceJuridique referenceJuridique;
    public ReglementVigueur reglementVigueur;

    public EtablissementDetailsDto(Etablissement etab) {
        if (etab == null) return;

        this.id = etab.getId();
        this.nomEtablissement = etab.getNomEtablissement();
        this.adresseEtablissement = etab.getAdresseEtablissement();
        this.telephoneEtablissement = etab.getTelephoneEtablissement();

        this.anneeId = etab.getAnneeId();
        this.provinceId = etab.getProvinceId();
        this.provedId = etab.getProvedId();
        this.sousProvedId = etab.getSousProvedId();

        FormSt form = etab.getFormSt();
        if (form != null) {
            this.informationsGenerale = form.getInformationsGenerale();
            this.localisationAdministrative = form.getLocalisationAdministrative();
            this.localisationScolaire = form.getLocalisationScolaire();
            this.referenceJuridique = form.getReferenceJuridique();
            this.reglementVigueur = form.getReglementVigueur();
        }
    }
}
