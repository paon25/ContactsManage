public class Main {
    public static void main(String[] args) {

        // Créer le gestionnaire de contacts
        ContactsManager myContactsManager = new ContactsManager();

        // --- Ajout des contacts ---
        myContactsManager.addContact(new Contact("Alice", "+225 01 02 03 04 05"));
        myContactsManager.addContact(new Contact("Bob", "+225 06 07 08 09 10"));
        myContactsManager.addContact(new Contact("Charlie", "+225 11 12 13 14 15"));
        myContactsManager.addContact(new Contact("Diana", "+225 16 17 18 19 20"));
        myContactsManager.addContact(new Contact("Ethan", "+225 21 22 23 24 25"));

        // Afficher tous les contacts
        myContactsManager.displayAllContacts();

        // Rechercher un contact et afficher son numéro
        System.out.println("\n=== Recherche de contact ===");
        Contact found = myContactsManager.searchContact("Alice");

        if (found != null) {
            System.out.println("Numéro de " + found.getName() + " : " + found.getPhoneNumber());
        }
    }
}