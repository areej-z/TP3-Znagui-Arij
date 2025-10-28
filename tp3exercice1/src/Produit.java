public class Produit {
    private int id;
    private String libelle;
    private String marque ;
    private double prix;
    public Produit(){}

    public Produit(int d,String l,String m){
        this.id=d;
        this.libelle=l;
        this.marque=m;
    }
    public Produit (int id,String libelle,String marque,double prix){
        this.id=id;
        this.libelle=libelle;
        this.marque=marque;
        if(prix>0){
            this.prix=prix;
        }else{
            this.prix=0;
        }
    }

    public void setPrix(double prix){
        this.prix=prix;
    }

    public double getprix(){
        return this.prix;
    }
    public void afficher(){
        System.out.println("identifant:"+id);
        System.out.println("libelle:"+libelle);
        System.out.println("marque:"+marque);
        System.out.println("prix:"+prix);
    }
}

