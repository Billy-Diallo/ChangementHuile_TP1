import java.util.ArrayList;

public class Pile {
    private ArrayList<String> elements;

    public Pile() {
        elements = new ArrayList<>();
    }

    // Empile avec affichage
    public void empiler(String element) {
        elements.add(element);
        System.out.println("→ Empile : " + element);
    }

    // Empile sans affichage (utilisée pour l'état initial)
public void empilerSilencieusement(String element) {
    elements.add(element);
}


    public String depiler() {
        if (estVide()) {
            System.out.println(" Impossible de dépiler : la pile est vide !");
            return null;
        }
        String element = elements.remove(elements.size() - 1);
        System.out.println("← Dépile : " + element);
        return element;
    }

    public boolean estVide() {
        return elements.isEmpty();
    }

    public void afficherPile() {
        System.out.println(" État actuel de la pile : " + elements);
    }
}
