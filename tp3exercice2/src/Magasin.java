
public class Magasin {
    private int id;
    private String adresse;
    private int capacite;
    private Produit[] produits;
    private int nbProduits;
    private static int totalProduits = 0;

    public Magasin(int id, String adresse, int capacite) {
        this.id = id;
        this.adresse = adresse;
        this.capacite = capacite;
        this.produits = new Produit[50];
        this.nbProduits = 0;
    }

    public void ajouterProduit(Produit p) {
        if (nbProduits < 50) {
            produits[nbProduits] = p;
            nbProduits++;
            totalProduits++;
        } else {
            System.out.println("Magasin plein");
        }
    }

    public void afficherMagasin() {
        System.out.println("Magasin ID: " + id + ", Adresse: " + adresse);
        for (int i = 0; i < nbProduits; i++) {
            System.out.println("- " + produits[i].getNom() + " : " + produits[i].getPrix());
        }
    }

    public static int getTotalProduits() {
        return totalProduits;
    }
}

