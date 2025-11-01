// src/main/java/org/epstesige/dto/EtablissementWithTypeDto.java
package org.epstesige.dto;

public class EtablissementWithTypeDto {
    public Long id;
    public String libelle;
    public String adresseEtablissement;
    public String telephoneEtablissement;
    public Long anneeId;
    public Long provinceId;
    public Long provedId;
    public Long sousProvedId;
    public Long territoireId;
    public String typeForm; // type du FormSt le plus récent

    public EtablissementWithTypeDto(Long id, String libelle,
                                    String adresseEtablissement, String telephoneEtablissement,
                                    Long anneeId, Long provinceId, Long provedId, Long sousProvedId, Long territoireId,
                                    String typeForm) {
        this.id = id;
        this.libelle = libelle;
        this.adresseEtablissement = adresseEtablissement;
        this.telephoneEtablissement = telephoneEtablissement;
        this.anneeId = anneeId;
        this.provinceId = provinceId;
        this.provedId = provedId;
        this.sousProvedId = sousProvedId;
        this.territoireId = territoireId;
        this.typeForm = typeForm;
    }
}
