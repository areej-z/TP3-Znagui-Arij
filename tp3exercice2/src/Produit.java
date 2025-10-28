package Magasin;

public class Produit {
    private int id;
    private String nom;
    private double prix;

    public Produit(int id, String nom, double prix) {
        this.id = id;
        this.nom = nom;
        setPrix(prix);
    }

    public int getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public double getPrix() {
        return prix;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setPrix(double prix) {
        if (prix >= 0)
            this.prix = prix;
        else
            System.out.println("Prix ne peut pas être négatif");
    }

    public void afficher() {
        System.out.println("ID: " + id + ", Nom: " + nom + ", Prix: " + prix);
    }
}
