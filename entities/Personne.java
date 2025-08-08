package entities;



public abstract class Personne {
    protected int id;
    protected String nom;
    protected String prenom;
    protected String adresse;
    
    // Constructeurs, getters et setters
    public Personne(int id, String nom, String prenom, String adresse) {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
        this.adresse = adresse;
    }
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getNom() {
        return nom;
    }
    public void setNom(String nom) {
        this.nom = nom;
    }
    public String getPrenom() {
        return prenom;
    }
    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }
    public String getAdresse() {
        return adresse;
    }
    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }
   
    public abstract String getTypePersonne();
 
    // Méthode pour afficher les informations de la personne
    public String afficherInformations() {
        return "ID: " + id + ", Nom: " + nom + ", Prénom: " + prenom + ", Adresse: " + adresse + ", Type: " + getTypePersonne();
    }
}