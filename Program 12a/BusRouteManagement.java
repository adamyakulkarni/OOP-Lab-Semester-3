import java.util.Iterator;
import java.util.LinkedList;
import java.util.Scanner;

public class BusRouteManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        LinkedList<String> busStops = new LinkedList<>();
        int choice;

        do {
            System.out.println("\nBus Route Management System:");
            System.out.println("1. Add bus stop at beginning");
            System.out.println("2. Add bus stop at end");
            System.out.println("3. Add bus stop at specified position");
            System.out.println("4. Remove bus stop by name");
            System.out.println("5. Remove bus stop by position");
            System.out.println("6. Search for a bus stop");
            System.out.println("7. Display complete bus route");
            System.out.println("8. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter bus stop name to add at beginning: ");
                    String firstStop = sc.nextLine().trim();
                    busStops.addFirst(firstStop);
                    System.out.println("Added \"" + firstStop + "\" at the beginning of the route.");
                    break;

                case 2:
                    System.out.print("Enter bus stop name to add at end: ");
                    String lastStop = sc.nextLine().trim();
                    busStops.addLast(lastStop);
                    System.out.println("Added \"" + lastStop + "\" at the end of the route.");
                    break;

                case 3:
                    System.out.print("Enter bus stop name: ");
                    String midStop = sc.nextLine().trim();
                    System.out.print("Enter position (1 to " + (busStops.size() + 1) + "): ");
                    int addPos = sc.nextInt();
                    sc.nextLine();
                    if (addPos >= 1 && addPos <= busStops.size() + 1) {
                        busStops.add(addPos - 1, midStop);
                        System.out.println("Added \"" + midStop + "\" at position " + addPos + ".");
                    } else {
                        System.out.println("Invalid position. Stop not added.");
                    }
                    break;

                case 4:
                    System.out.print("Enter bus stop name to remove: ");
                    String removeName = sc.nextLine().trim();
                    if (busStops.remove(removeName)) {
                        System.out.println("Removed \"" + removeName + "\" from the route.");
                    } else {
                        System.out.println("Bus stop \"" + removeName + "\" not found in the route.");
                    }
                    break;

                case 5:
                    if (busStops.isEmpty()) {
                        System.out.println("Route is empty. Nothing to remove.");
                        break;
                    }
                    System.out.print("Enter position to remove (1 to " + busStops.size() + "): ");
                    int remPos = sc.nextInt();
                    sc.nextLine();
                    if (remPos >= 1 && remPos <= busStops.size()) {
                        String removed = busStops.remove(remPos - 1);
                        System.out.println("Removed \"" + removed + "\" from position " + remPos + ".");
                    } else {
                        System.out.println("Invalid position. No bus stop removed.");
                    }
                    break;

                case 6:
                    System.out.print("Enter bus stop name to search: ");
                    String searchStop = sc.nextLine().trim();
                    int index = busStops.indexOf(searchStop);
                    if (index != -1) {
                        System.out.println("Bus stop \"" + searchStop + "\" found at position " + (index + 1) + ".");
                    } else {
                        System.out.println("Bus stop \"" + searchStop + "\" not found in the route.");
                    }
                    break;

                case 7:
                    if (busStops.isEmpty()) {
                        System.out.println("No bus stops in the route.");
                    } else {
                        System.out.println("\nComplete Bus Route:");
                        Iterator<String> it = busStops.iterator();
                        int pos = 1;
                        while (it.hasNext()) {
                            System.out.println(pos + ". " + it.next());
                            pos++;
                        }
                    }
                    break;

                case 8:
                    System.out.println("Exiting Bus Route Management System.");
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 8);

        sc.close();
    }
}
