import java.util.ArrayList;
import java.util.List;

public class ContactsManager {
    // Liste pour stocker les contacts
    private final List<Contact> contacts;

    // Constructeur par défaut
    public ContactsManager() {
        this.contacts = new ArrayList<>();
    }

    // Méthode pour ajouter un contact
    public void addContact(Contact contact) {
        contacts.add(contact);
        System.out.println("Contact ajouté : " + contact.getName());
    }

    // Méthode pour rechercher un contact par nom
    public Contact searchContact(String name) {
        for (Contact contact : contacts) {
            if (contact.getName().equalsIgnoreCase(name)) {
                return contact;
            }
        }
        System.out.println("Contact '" + name + "' non trouvé.");
        return null;
    }

    // Méthode pour afficher tous les contacts
    public void displayAllContacts() {
        if (contacts.isEmpty()) {
            System.out.println("Aucun contact disponible.");
        } else {
            System.out.println("\n=== Liste des contacts ===");
            for (Contact contact : contacts) {
                System.out.println(contact);
            }
        }
    }
}