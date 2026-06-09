import java.util.*;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

public class IFriendContactOrganizer {
    
    private static String[] ids = new String[0];
    private static String[] names = new String[0];
    private static String[] phones = new String[0];
    private static String[] companies = new String[0];
    private static double[] salaries = new double[0];
    private static String[] birthdays = new String[0];

    private static final Scanner input = new Scanner(System.in);
    private static int idCounter = 1;

    public static void main(String[] args) {
        homePage();
    }

   
    public static void homePage() {
       System.out.println("    /$$ /$$$$$$$$ /$$$$$$$$ /$$$$$$ /$$$$$$$$ /$$  /$$ /$$$$$$$$");
        System.out.println("   |_/ | $$_____/| $$__  $$|_  $$_/| $$_____/| $$$ | $$| $$__  $$");
        System.out.println("    /$$| $$      | $$  \\ $$  | $$  | $$      | $$$$| $$| $$  \\ $$");
        System.out.println("   | $$| $$$$$   | $$$$$$$/  | $$  | $$$$$   | $$ $$ $$| $$  | $$");
        System.out.println("   | $$| $$__/   | $$__  $$  | $$  | $$__/   | $$  $$$$| $$  | $$");
        System.out.println("   | $$| $$      | $$  \\ $$  | $$  | $$      | $$\\  $$$| $$  | $$");
        System.out.println("   | $$| $$      | $$  | $$ /$$$$$$| $$$$$$$$| $$ \\  $$| $$$$$$$/");
        System.out.println("   |__/|__/      |__/  |__/|______/|________/|__/  \\__/|_______/ ");
        System.out.println("\n   _____            _             _       ____                        _               ");
        System.out.println("  / ____|          | |           | |     / __ \\                      (_)              ");
        System.out.println(" | |     ___  _ __ | |_ __ _  ___| |_   | |  | |_ __ __ _  __ _ _ __  _ _______ _ __ ");
        System.out.println(" | |    / _ \\| '_ \\| __/ _` |/ __| __|  | |  | | '__/ _` |/ _` | '_ \\| |_  / _ \\ '__|");
        System.out.println(" | |___| (_) | | | | || (_| | (__| |_   | |__| | | | (_| | (_| | | | | |/ /  __/ |   ");
        System.out.println("  \\_____\\___/|_| |_|\\__\\__,_|\\___|\\__|   \\____/|_|  \\__, |\\__,_|_| |_|_/___\\___|_|   ");
        System.out.println("                                                     __/ |                            ");
        System.out.println("                                                    |___/                             ");
        System.out.println("======================================================================================");

        System.out.println("\n\t[01] ADD Contacts");
        System.out.println("\t[02] UPDATE Contacts");
        System.out.println("\t[03] DELETE Contacts");
        System.out.println("\t[04] SEARCH Contacts");
        System.out.println("\t[05] LIST Contacts");
        System.out.println("\t[06] Exit");
        System.out.print("\nEnter an option to continue -> ");

        int option = input.nextInt();
        input.nextLine(); // clear buffer

        switch (option) {
            case 1: addContact(); break;
            case 2: updateContact(); break;
            case 3: deleteContact(); break;
            case 4: searchContact(); break;
            case 5: listContacts(); break;
            case 6: System.exit(0);
            default: homePage();
        }
    }


    public static void addContact() {
        System.out.println("\n+-------------------------------------------------------+");
        System.out.println("|                  Add Contact to the list              |");
        System.out.println("+-------------------------------------------------------+");

        String id = String.format("C%04d", idCounter);
        System.out.println("\n" + id);
        System.out.println("======");

        System.out.print("Name            : ");
        String name = input.nextLine();

        String phone;
        while (true) {
            System.out.print("Phone Number    : ");
            phone = input.nextLine();
            if (isValidPhone(phone)) break;
            System.out.println("\n\tInvalid phone number... [cite: 105]");
            System.out.print("\nDo you want to add phone number again (Y/N): ");
            if (input.nextLine().equalsIgnoreCase("N")) { homePage(); return; }
        }

        System.out.print("Company Name    : ");
        String company = input.nextLine();

        System.out.print("Salary          : ");
        double salary = input.nextDouble();
        input.nextLine();

        String bday;
        while (true) {
            System.out.print("B'Day(YYYY-MM-DD): ");
            bday = input.nextLine();
            if (isValidBirthday(bday)) break;
            System.out.println("\n\tInvalid Birthday... ");
            System.out.print("\nDo you want to input birthday again (Y/N): ");
            if (input.nextLine().equalsIgnoreCase("N")) { homePage(); return; }
        }

        extendArrays();
        int last = ids.length - 1;
        ids[last] = id;
        names[last] = name;
        phones[last] = phone;
        companies[last] = company;
        salaries[last] = salary;
        birthdays[last] = bday;
        idCounter++;

        System.out.println("\n\tContact has been added successfully...");
        System.out.print("\nDo you want to add another Contact (Y/N): ");
        if (input.nextLine().equalsIgnoreCase("Y")) addContact();
        else homePage();
    }

   
    public static void updateContact() {
        System.out.println("\n+-------------------------------------------------------+");
        System.out.println("|                     UPDATE Contact                    |");
        System.out.println("+-------------------------------------------------------+");
        System.out.print("\nSearch Contact by Name or Phone Number - ");
        String search = input.nextLine();
        int index = findIndex(search);

        if (index == -1) {
            System.out.println("\n\tNo contact found for " + search);
            System.out.print("\nDo you want to try a new search (Y/N): ");
            if (input.nextLine().equalsIgnoreCase("Y")) updateContact();
            else homePage();
            return;
        }

        printContact(index);
        System.out.println("\nWhat do you want to update...");
        System.out.println("\n\t[01] Name");
        System.out.println("\t[02] Phone Number");
        System.out.println("\t[03] Company Name");
        System.out.println("\t[04] Salary");
        System.out.print("\nEnter an option to continue -> ");
        int option = input.nextInt();
        input.nextLine();

        switch (option) {
            case 1:
                System.out.println("\n Update Name");
                System.out.println(" ============");
                System.out.print("Input new name - ");
                names[index] = input.nextLine();
                break;
            case 2:
                System.out.println("\n Update Phone Number");
                System.out.println(" =====================");
                System.out.print("Input new phone number - ");
                phones[index] = input.nextLine();
                break;
            case 3:
                System.out.println("\n Update Company Name");
                System.out.println(" ====================");
                System.out.print("Input new company name - ");
                companies[index] = input.nextLine();
                break;
            case 4:
                System.out.println("\n Update Salary");
                System.out.println(" ==============");
                System.out.print("Input new salary - ");
                salaries[index] = input.nextDouble();
                input.nextLine();
                break;
        }

        System.out.println("\n\tContact has been updated successfully...");
        System.out.print("\nDo you want to update another Contact (Y/N): ");
        if (input.nextLine().equalsIgnoreCase("Y")) updateContact();
        else homePage();
    }

   
    public static void deleteContact() {
        System.out.println("\n+-------------------------------------------------------+");
        System.out.println("|                     DELETE Contact                    |");
        System.out.println("+-------------------------------------------------------+");
        System.out.print("\nSearch Contact by Name or Phone Number - ");
        String search = input.nextLine();
        int index = findIndex(search);

        if (index != -1) {
            printContact(index);
            System.out.print("\nDo you want to delete this Contact (Y/N): ");
            if (input.nextLine().equalsIgnoreCase("Y")) {
                removeAtIndex(index);
                System.out.println("\n\tContact has been deleted successfully...");
            }
        } else {
            System.out.println("\n\tNo contact found for " + search);
        }

        System.out.print("\nDo you want to delete another Contact (Y/N): ");
        if (input.nextLine().equalsIgnoreCase("Y")) deleteContact();
        else homePage();
    }

   
    public static void searchContact() {
        System.out.println("\n+-------------------------------------------------------+");
        System.out.println("|                     SEARCH Contact                    |");
        System.out.println("+-------------------------------------------------------+");
        System.out.print("\nSearch Contact by Name or Phone Number - ");
        String search = input.nextLine();
        int index = findIndex(search);

        if (index != -1) {
            printContact(index);
        } else {
            System.out.println("\n\tNo contact found for " + search);
        }

        System.out.print("\nDo you want to search another contact (Y/N): ");
        if (input.nextLine().equalsIgnoreCase("Y")) searchContact();
        else homePage();
    }

 
    public static void listContacts() {
		System.out.println("\n+-------------------------------------------------------+");
        System.out.println("|                     List Contact                      |");
        System.out.println("+-------------------------------------------------------+");
        System.out.println("\n[01] Sort by Name\n[02] Sort by Salary\n[03] Sort by Birthday");
        System.out.print("Option -> ");
        int sortType = input.nextInt(); input.nextLine();

        switch (sortType) {
            case 1: sortByName(); 
            System.out.println("\n+-------------------------------------------------------+");
			System.out.println("|                     Sort By Name                      |");
			System.out.println("+-------------------------------------------------------+");
            break;
            case 2: sortBySalary(); 
            System.out.println("\n+-------------------------------------------------------+");
			System.out.println("|                     Sort By Salary                    |");
			System.out.println("+-------------------------------------------------------+");
            break;
            case 3: sortByBirthday(); 
            System.out.println("\n+-------------------------------------------------------+");
			System.out.println("|                     Sort By Birthday                  |");
			System.out.println("+-------------------------------------------------------+");
            break;
        }

        printTable();
        System.out.print("\nGo back to Main Menu (Y/N): ");
        if (input.nextLine().equalsIgnoreCase("Y")) homePage();
    }

    
    private static void sortByName() {
        for (int i = 0; i < names.length - 1; i++) {
            for (int j = 0; j < names.length - 1 - i; j++) {
                if (names[j].compareToIgnoreCase(names[j + 1]) > 0) swap(j, j + 1);
            }
        }
    }

    private static void sortBySalary() {
        for (int i = 0; i < salaries.length - 1; i++) {
            for (int j = 0; j < salaries.length - 1 - i; j++) {
                if (salaries[j] < salaries[j + 1]) swap(j, j + 1);
            }
        }
    }

    private static void sortByBirthday() {
        for (int i = 0; i < birthdays.length - 1; i++) {
            for (int j = 0; j < birthdays.length - 1 - i; j++) {
                if (birthdays[j].compareTo(birthdays[j + 1]) > 0) swap(j, j + 1);
            }
        }
    }

    private static void swap(int i, int j) {
        String tId = ids[i]; ids[i] = ids[j]; ids[j] = tId;
        String tNm = names[i]; names[i] = names[j]; names[j] = tNm;
        String tPh = phones[i]; phones[i] = phones[j]; phones[j] = tPh;
        String tCo = companies[i]; companies[i] = companies[j]; companies[j] = tCo;
        double tSa = salaries[i]; salaries[i] = salaries[j]; salaries[j] = tSa;
        String tBd = birthdays[i]; birthdays[i] = birthdays[j]; birthdays[j] = tBd;
    }

    private static void printTable() {
        System.out.println("\n+-------+-----------+------------+------------+------------+------------+");
        System.out.printf("| %-5s | %-9s | %-10s | %-10s | %-10s | %-10s |\n", "ID", "Name", "Phone", "Company", "Salary", "Birthday");
        System.out.println("+-------+-----------+------------+------------+------------+------------+");
        for (int i = 0; i < ids.length; i++) {
            System.out.printf("| %-5s | %-9s | %-10s | %-10s | %-10.2f | %-10s |\n", ids[i], names[i], phones[i], companies[i], salaries[i], birthdays[i]);
        }
        System.out.println("+-------+-----------+------------+------------+------------+------------+");
    }

    
    private static boolean isValidPhone(String p) { return p.startsWith("0") && p.length() == 10; }
    private static boolean isValidBirthday(String b) {
        try { return LocalDate.parse(b).isBefore(LocalDate.now()); } catch (Exception e) { return false; }
    }
    private static int findIndex(String s) {
        for (int i = 0; i < names.length; i++) if (names[i].equalsIgnoreCase(s) || phones[i].equals(s)) return i;
        return -1;
    }
    private static void printContact(int i) {
        System.out.println("\nID: " + ids[i] + " | Name: " + names[i] + " | Salary: " + salaries[i]);
    }
    private static void extendArrays() {
        ids = Arrays.copyOf(ids, ids.length + 1);
        names = Arrays.copyOf(names, names.length + 1);
        phones = Arrays.copyOf(phones, phones.length + 1);
        companies = Arrays.copyOf(companies, companies.length + 1);
        salaries = Arrays.copyOf(salaries, salaries.length + 1);
        birthdays = Arrays.copyOf(birthdays, birthdays.length + 1);
    }
    private static void removeAtIndex(int index) {
        int len = ids.length - 1;
        String[] nIds = new String[len]; String[] nNames = new String[len];
        for (int i = 0, k = 0; i < ids.length; i++) {
            if (i == index) continue;
            nIds[k] = ids[i]; nNames[k++] = names[i];
        }
        ids = nIds; names = nNames; 
    }
}
