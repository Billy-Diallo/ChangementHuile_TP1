import java.util.Scanner;

public class ChangementHuile {
    public static void main(String[] args) {
        System.setProperty("file.encoding", "UTF-8");

        Scanner clavier = new Scanner(System.in);
        Pile pile = new Pile();

        // État initial
       pile.empilerSilencieusement("Capot");
        pile.empilerSilencieusement("Bouchon haut du réservoir");
        pile.empilerSilencieusement("Bouchon bas du réservoir");
        pile.empilerSilencieusement("Bouchon de la boîte d’huile");



        System.out.println("\n=== Simulation interactive du changement d’huile ===");
        pile.afficherPile();

        boolean quitter = false;

        while (!quitter) {
            System.out.println("""
                    
            Que voulez-vous faire ?
            1. Ouvrir un élément (dépiler)
            2. Fermer un élément (empiler)
            3. Afficher la pile
            4. Quitter
            Votre choix : 
            """);

            int choix = clavier.nextInt();
            clavier.nextLine(); // pour consommer le retour à la ligne

            switch (choix) {
                case 1 -> {
                    pile.depiler();
                }
                case 2 -> {
                    System.out.print("Nom de l’élément à fermer (empiler) : ");
                    String element = clavier.nextLine();
                    pile.empiler(element);
                }
                case 3 -> pile.afficherPile();
                case 4 -> {
                    quitter = true;
                    System.out.println(" Fin de la simulation !");
                }
                default -> System.out.println(" Choix invalide !");
            }
        }

        clavier.close();
    }
}
