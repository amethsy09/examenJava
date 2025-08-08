package entities;

public enum TypeTransaction {
    DEPOT("Dépôt"),
    RETRAIT("Retrait"),
    TRANSFERT_ENTREE("Transfert entrant"),
    TRANSFERT_SORTIE("Transfert sortant"),
    PAIEMENT("Paiement"),
    FRAIS("Frais de transfert"),
    ANNULATION("Annulation de dépôt");

    private String libelle;

    TypeTransaction(String libelle) {
        this.libelle = libelle;
    }

    public String getLibelle() {
        return libelle;
    }

    @Override
    public String toString() {
        return libelle;
    }
}