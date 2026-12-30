import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class ContactManagementSystem {
    static class Contact {
        int id;
        String name, phone, email, city;

        Contact(int id, String name, String phone, String email, String city) {
            this.id = id;
            this.name = name;
            this.phone = phone;
            this.email = email;
            this.city = city;
        }

        public String toString() {
            return "ID: " + id + "\nName: " + name + "\nPhone: " + phone
                    + "\nEmail: " + email + "\nCity: " + city;
        }
    }

    private static final Map<Integer, Contact> contacts = new HashMap<>();
    private static final Scanner scanner = new Scanner(System.in);

    private static int readInteger() {
        while (true) {
            try {
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.print("Please enter a valid number: ");
            }
        }
    }

    private static void addContact() {
        System.out.print("Enter contact ID: ");
        int id = readInteger();
        if (contacts.containsKey(id)) {
            System.out.println("A contact with this ID already exists.");
            return;
        }

        System.out.print("Enter name: ");
        String name = scanner.nextLine();
        System.out.print("Enter phone number: ");
        String phone = scanner.nextLine();
        System.out.print("Enter email address: ");
        String email = scanner.nextLine();
        System.out.print("Enter city: ");
        String city = scanner.nextLine();

        contacts.put(id, new Contact(id, name, phone, email, city));
        System.out.println("Contact added successfully.");
    }

    private static void viewContacts() {
        if (contacts.isEmpty()) {
            System.out.println("No contacts available.");
            return;
        }
        System.out.println("\n----- ALL CONTACTS -----");
        for (Contact contact : contacts.values()) {
            System.out.println(contact);
            System.out.println("------------------------");
        }
    }

    private static void searchContact() {
        System.out.print("Enter contact ID to search: ");
        int id = readInteger();
        Contact contact = contacts.get(id);
        if (contact == null) {
            System.out.println("Contact not found.");
        } else {
            System.out.println("\nContact found:\n" + contact);
        }
    }

    private static void updateContact() {
        System.out.print("Enter contact ID to update: ");
        int id = readInteger();
        Contact contact = contacts.get(id);
        if (contact == null) {
            System.out.println("Contact not found.");
            return;
        }

        System.out.print("Enter new name: ");
        contact.name = scanner.nextLine();
        System.out.print("Enter new phone number: ");
        contact.phone = scanner.nextLine();
        System.out.print("Enter new email address: ");
        contact.email = scanner.nextLine();
        System.out.print("Enter new city: ");
        contact.city = scanner.nextLine();
        System.out.println("Contact updated successfully.");
    }

    private static void deleteContact() {
        System.out.print("Enter contact ID to delete: ");
        int id = readInteger();
        if (contacts.remove(id) != null) {
            System.out.println("Contact deleted successfully.");
        } else {
            System.out.println("Contact not found.");
        }
    }

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n===== CONTACT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Contact");
            System.out.println("2. View All Contacts");
            System.out.println("3. Search Contact");
            System.out.println("4. Update Contact");
            System.out.println("5. Delete Contact");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            int choice = readInteger();
            switch (choice) {
                case 1: addContact(); break;
                case 2: viewContacts(); break;
                case 3: searchContact(); break;
                case 4: updateContact(); break;
                case 5: deleteContact(); break;
                case 6:
                    System.out.println("Thank you for using Contact Management System.");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid choice. Please select 1 to 6.");
            }
        }
    }
}
