package entities;

public class Client extends Personne {
    private String telephone;
    private String numeroCNI;
    private String photoRecto;
    private String photoVerso;
    private String mot_de_passe;

    public Client() {
        super(0, null, null, null);
    }

    public Client(int id, String nom, String prenom, String adresse, String telephone, 
                  String numeroCNI, String photoRecto, String photoVerso, String mot_de_passe) {
        super(id, nom, prenom, adresse);
        this.telephone = telephone;
        this.numeroCNI = numeroCNI;
        this.photoRecto = photoRecto;
        this.photoVerso = photoVerso;
        this.mot_de_passe = mot_de_passe;
    }

    // Getters & Setters spécifiques à Client
    public String getTelephone() { return telephone; }
    public void setTelephone(String telephone) { this.telephone = telephone; }

    public String getNumeroCNI() { return numeroCNI; }
    public void setNumeroCNI(String numeroCNI) { this.numeroCNI = numeroCNI; }

    public String getPhotoRecto() { return photoRecto; }
    public void setPhotoRecto(String photoRecto) { this.photoRecto = photoRecto; }

    public String getPhotoVerso() { return photoVerso; }
    public void setPhotoVerso(String photoVerso) { this.photoVerso = photoVerso; }

    public String getMot_de_passe() { return mot_de_passe; }
    public void setMot_de_passe(String mot_de_passe) { this.mot_de_passe = mot_de_passe; }

    @Override
    public String getTypePersonne() {
        return "Client";
    }
}
