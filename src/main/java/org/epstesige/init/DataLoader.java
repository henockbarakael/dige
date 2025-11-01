package org.epstesige.init;

import org.epstesige.models.Cycle;
import org.epstesige.models.NiveauEnseignement;

import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class DataLoader {

    @PostConstruct
    @Transactional
    void init() {
        if (!NiveauEnseignement.listAll().isEmpty()) {
            return; // déjà initialisé
        }

        NiveauEnseignement pre = new NiveauEnseignement();
        pre.nom = "Pré-primaire";
        pre.description = "Cycle de 3 ans, enfants de 3 à 5 ans, formation petite enfance.";
        pre.dureeAnnees = 3;
        pre.ageMinimum = 3;
        pre.persist();

        NiveauEnseignement primaire = new NiveauEnseignement();
        primaire.nom = "Primaire";
        primaire.description = "Cycle de 6 ans réparti en trois degrés : élémentaire, moyen, terminal.";
        primaire.dureeAnnees = 6;
        primaire.ageMinimum = 6;
        primaire.persist();

        NiveauEnseignement secondaire = new NiveauEnseignement();
        secondaire.nom = "Secondaire";
        secondaire.description = "Comprend 4 cycles : éducation de base, humanités, cycle professionnel, arts et métiers.";
        // secondaire.persist();

        // cycles pour secondaire
        Cycle eduBase = new Cycle();
        eduBase.nom = "Éducation de base";
        eduBase.description = "7ème et 8ème année (éducation de base).";
        eduBase.dureeAnnees = 2;
        secondaire.addCycle(eduBase);

        Cycle humanites = new Cycle();
        humanites.nom = "Humanités";
        humanites.description = "Durée 4 ans (enseignement général, normal et technique).";
        humanites.dureeAnnees = 4;
        secondaire.addCycle(humanites);

        Cycle pro = new Cycle();
        pro.nom = "Cycle professionnel";
        pro.description = "Durée 4 à 5 ans selon options.";
        secondaire.addCycle(pro);

        Cycle arts = new Cycle();
        arts.nom = "Arts et Métiers";
        arts.description = "Durée 3 ans, options de type professionnel.";
        arts.dureeAnnees = 3;
        secondaire.addCycle(arts);
        

        secondaire.persist();
        // NOTE: pour simplicité ci-dessus, tu peux faire explicitement persist() après addCycle.
    }

    // (optionnel) helper si tu veux garder le code propre — sinon tu peux persister chaque entité explicitement.
}