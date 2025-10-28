public class TestMagasin {
    public static void main(String[] args) {
        Produit p1 = new Produit(1, "Lait", 1.2);
        Produit p2 = new Produit(2, "Yaourt", 0.8);
        Produit p3 = new Produit(3, "Tomate", 1.0);

        Magasin m1 = new Magasin(1, "Tunis", 50);
        Magasin m2 = new Magasin(2, "Sousse", 50);

        m1.ajouterProduit(p1);
        m1.ajouterProduit(p2);
        m2.ajouterProduit(p3);

        m1.afficherMagasin();
        m2.afficherMagasin();

        System.out.println("Total produits: " + Magasin.getTotalProduits());
    }
}
