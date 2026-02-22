package task;
import java.util.ArrayList;
import java.util.Scanner;

// Contact class (Stores data)
class Contact {
    String name;
    String phone;
    String email;

    // Constructor
    public Contact(String name, String phone, String email) {
        this.name = name;
        this.phone = phone;
        this.email = email;
    }

    public void display() {
        System.out.println("Name  : " + name);
        System.out.println("Phone : " + phone);
        System.out.println("Email : " + email);
        System.out.println("------------------------");
    }
}

// Main System Class
public class ContactManagementSystem {

    static ArrayList<Contact> contacts = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void addContact() {
        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Phone: ");
        String phone = sc.nextLine();

        System.out.print("Enter Email: ");
        String email = sc.nextLine();

        contacts.add(new Contact(name, phone, email));
        System.out.println("✅ Contact Added Successfully!");
    }

    public static void viewContacts() {
        if (contacts.isEmpty()) {
            System.out.println("No contacts found.");
            return;
        }

        for (int i = 0; i < contacts.size(); i++) {
            System.out.println("Contact ID: " + i);
            contacts.get(i).display();
        }
    }

    public static void updateContact() {
        viewContacts();
        if (contacts.isEmpty()) return;

        System.out.print("Enter Contact ID to update: ");
        int id = sc.nextInt();
        sc.nextLine();

        if (id >= 0 && id < contacts.size()) {
            System.out.print("Enter New Name: ");
            contacts.get(id).name = sc.nextLine();

            System.out.print("Enter New Phone: ");
            contacts.get(id).phone = sc.nextLine();

            System.out.print("Enter New Email: ");
            contacts.get(id).email = sc.nextLine();

            System.out.println("✅ Contact Updated Successfully!");
        } else {
            System.out.println("Invalid Contact ID!");
        }
    }

    public static void deleteContact() {
        viewContacts();
        if (contacts.isEmpty()) return;

        System.out.print("Enter Contact ID to delete: ");
        int id = sc.nextInt();
        sc.nextLine();

        if (id >= 0 && id < contacts.size()) {
            contacts.remove(id);
            System.out.println("✅ Contact Deleted Successfully!");
        } else {
            System.out.println("Invalid Contact ID!");
        }
    }

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n===== Contact Management System =====");
            System.out.println("1. Add Contact");
            System.out.println("2. View Contacts");
            System.out.println("3. Update Contact");
            System.out.println("4. Delete Contact");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    addContact();
                    break;
                case 2:
                    viewContacts();
                    break;
                case 3:
                    updateContact();
                    break;
                case 4:
                    deleteContact();
                    break;
                case 0:
                    System.out.println("Exiting... Thank you!");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 0);

        sc.close();
    }
}