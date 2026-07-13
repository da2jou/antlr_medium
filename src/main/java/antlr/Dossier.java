package antlr;

import java.util.EnumSet;
import java.util.Set;

public class Dossier {

    public enum Justificatif {
        CNI, PASSEPORT, TITRE_SEJOUR, DOMICILE, CONTRAT_TRAVAIL, ATT_IMPOTS
    }

    private final Set<Justificatif> justificatifsPresents;
    private final int age;
    private final int revenu;

    public Dossier(Set<Justificatif> justificatifsPresents, int age, int revenu) {
        this.justificatifsPresents = EnumSet.copyOf(justificatifsPresents);
        this.age = age;
        this.revenu = revenu;
    }

    public boolean possede(Justificatif justificatif) {
        return justificatifsPresents.contains(justificatif);
    }

    public boolean possede(String nomJustificatif) {
        return possede(Justificatif.valueOf(nomJustificatif));
    }

    public int getAge() {
        return age;
    }

    public int getRevenu() {
        return revenu;
    }
    
    public int propriete(String nomPropriete) {
        return switch (nomPropriete) {
            case "AGE" -> age;
            case "REVENU" -> revenu;
            default -> throw new IllegalArgumentException("Propriété inconnue : " + nomPropriete);
        };
    }

}