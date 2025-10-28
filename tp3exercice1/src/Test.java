public class Test {
    public static void main(String[]args){
        Produit P1=new Produit();
        Produit P2=new Produit(1021,"lait","delice");
        Produit P3=new Produit(2510,"yaourt","vita lait");
        Produit P4=new Produit(3250,"tomate","sicam",1200);
        P1.afficher();
        P2.afficher();
        P3.afficher();
        P4.afficher();
        P2.setPrix(0.700);
        P2.afficher();
        P3.setPrix(0.550);
         P1=new Produit(3660,"frommage","precedent",8000);
        System.out.println("les produit pres modifications :");
        P1.afficher();
        P2.afficher();
        P3.afficher();
        P4.afficher();
        System.out.println(P1);


    }
}
