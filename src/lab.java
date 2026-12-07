import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class lab {
    private static ArrayList<String> list = new ArrayList<>(Arrays.asList(
            "P-51 Mustang", "P-40 Warhawk", "P-61 Black Widow", "B-29 Superfortress", "F4U corsair",
            "B-17 flying fortress", "F6F hellcat", "F7F Tigercat", "F8F Bearcat", "A-36 Apache"
    ));
    private static Scanner in = new Scanner(System.in);

    public static void main(String[] args) {
        boolean done = false;
        String menuChoice;

        do {
            printList();
            System.out.println("\nMenu Options:");
            System.out.println("A - Add an item to the list");
            System.out.println("D - Delete an item from the list");
            System.out.println("P - Print the list");
            System.out.println("Q - Quit the program");

            menuChoice = InputHelper.getRegExString(in, "Enter your choice [A, D, P, Q]", "[AaDdPpQq]");

            switch (menuChoice.toUpperCase()) {
                case "A":
                    addItem();
                    break;
                case "D":
                    deleteItem();
                    break;
                case "P":
                    printList();
                    break;
                case "Q":
                    done = quitProgram();
                    break;
            }
        } while (!done);

        System.out.println("Program terminated. Goodbye!");
    }

    private static void addItem() {
        String newItem = InputHelper.getNonZeroLenString(in, "Enter the item to add to the list");
        list.add(newItem);
        System.out.println("\"" + newItem + "\" has been added to the list.");
    }

    private static void deleteItem() {
        if (list.isEmpty()) {
            System.out.println("The list is currently empty. Nothing to delete.");
            return;
        }
        int index = InputHelper.getRangedInt(in, "Enter the index of the item to delete", 0, list.size() - 1);
        String removedItem = list.remove(index);
        System.out.println("\"" + removedItem + "\" has been removed from the list.");
    }

    private static void printList() {
        System.out.println("\n--- Current List ---");
        if (list.isEmpty()) {
            System.out.println("[The list is empty]");
        } else {
            for (int i = 0; i < list.size(); i++) {
                System.out.println(i + " - " + list.get(i));
            }
        }
        System.out.println("--------------------");
    }

    private static boolean quitProgram() {
        return InputHelper.getYNConfirm(in, "Are you sure you want to quit?");
    }
}

