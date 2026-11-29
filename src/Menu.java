package src;

// Imports libraries
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

// Menu class
public class Menu
{
   private final DatabaseConnect databaseConnect; // Connects with the database

   // Constructor creates connection with the database
   public Menu(DatabaseConnect databaseConnect)
{
       this.databaseConnect = databaseConnect;
   }

   public static void main(String[] args)
   {

       DatabaseConnect conn = new DatabaseConnect(); // Creates a connection with the database
       Menu menu = new Menu(conn);

       menu.displayMainMenu(); // Displays main menu
       int mainMenuChoice = menu.validateInput(3, "option number"); // Requests and validates the option number from three options

       if (mainMenuChoice == 1) // If the user selects option 1, "View facilities"
       {
           menu.displayViewFacilitiesMenu(); // Displays a submenu
           int viewFacilitiesMenuChoice = menu.validateInput(3, "option number"); // Requests and validates the option number from three options

           if (viewFacilitiesMenuChoice == 1) // If the user selects option 1, "View all facilities"
           {
               // Displays submenu
               System.out.println("1) Display all facilities");
               System.out.println("2) Select a category");
               System.out.println("Enter option number: ");

               int option = menu.validateInput(2, "option number"); // Requests and validates the option number from two options

               if (option == 1) // If the user selects option 1, "Display all facilities"
               {
                   menu.displayFacilityReport(); // Displays all the facilities
               }
               else // If the user selects option 2, "Select a category"
               {
                   menu.displayAllCategories(); // Displays all categories
                   menu.displayFacilityReport(menu.validateInput(conn.getNumberOfCategories(), "category ID")); // Requests and validates the category ID with the number of categories, and displays the facilities of the chosen category
               }
           }
           else if (viewFacilitiesMenuChoice == 2) // If the user selects option 2, "View specific facility"
           {
               menu.displayAllFacilities(); // Displays all facilities
               System.out.println("Enter a facility ID: "); // Requests the user to enter the ID of the facility they wish to view
               menu.displaySpecificFacility(menu.validateInput(conn.getNumberOfFacilities(), "facility ID")); // Validates the facility ID with the number of facilities, and displays the details of the chosen facility
           }
           else // If the user selects option 3, "View open facilities"
           {
               // Displays a submenu
               System.out.println("1) Display all open facilities");
               System.out.println("2) Select a category");
               System.out.println("Enter option number: ");

               int option = menu.validateInput(2, "option number"); // // Requests and validates the option number from two options

               if (option == 1) // If the user selects option 1, "Display all open facilities"
               {
                   menu.displayOpenFacilityReport(); // Displays the details for all open facilities
               }
               else // If the user selects option 2, "Select a category"
               {
                   menu.displayAllCategories(); // Displays all categories
                   menu.displayOpenFacilityReport(menu.validateInput(conn.getNumberOfCategories(), "category ID")); // Requests and validates the category ID with the number of categories, and displays the open facilities of the chosen category
               }
           }
       }
       else if (mainMenuChoice == 2) // If the user selects option 2, "Find shortest route"
       {
           menu.displayAllFacilities(); // Displays all the facilities

           // Requests and validates the starting facility ID with the number of facilities
           System.out.println("Enter the ID of the facility you are currently at: ");
           int startingFacilityID = menu.validateInput(conn.getNumberOfFacilities(), "facility ID");

           // Requests and validates the destination facility ID with the number of facilities
           System.out.println("Enter the ID of the destination facility: ");
           int destinationFacilityID = menu.validateInput(conn.getNumberOfFacilities(), "facility ID");

           menu.findShortestRoute(startingFacilityID, destinationFacilityID); // Finds the shortest route between the starting facility and the destination facility
       }
       else // If the user selects option 3, "Navigation history"
       {
           menu.displayNavigationHistoryMenu(); // Displays a submenu
           int navigationHistoryMenuChoice = menu.validateInput(2, "option number"); // Requests and validates the option number from two options

           if (navigationHistoryMenuChoice == 1) // If the user selects option 1, "View navigation history"
           {
               // Displays a submenu
               System.out.println("1) View all");
               System.out.println("2) View history of a specific date");
               System.out.println("Enter option number: ");

               int option = menu.validateInput(2, "option number"); // Requests and validates the option number from two options

               if (option == 1) // If the user selects option 1, "View all"
               {
                   menu.displayNavigationHistory(); // Displays the full navigation history
               }
               else // If the user selects option 2, "View history of a specific date"
               {
                   // Requests and validates the date, and displays the navigation history for the provided date
                   System.out.println("Enter a date (YYYY-MM-DD): ");
                   menu.displayNavigationHistory(menu.validateDate());
               }
           }
           else // If the user selects option 2, "Delete navigation history"
           {
               // Displays submenu
               System.out.println("1) Delete all");
               System.out.println("2) Delete history of a specific date");
               System.out.println("Enter option number: ");

               int option = menu.validateInput(2, "option number"); // Requests and validates the option number from two options

               if (option == 1) // If the user selects option number 1, "Delete all"
               {
                   menu.deleteNavigationHistory(); // Deletes the entire navigation history
               }
               else // If the user selects option 2, "Delete history of a specific date"
               {
                   // Requests and validates the date, and deletes the navigation history for the provided date
                   System.out.println("Enter a date (YYYY-MM-DD): ");
                   menu.deleteNavigationHistory(menu.validateDate());
               }
           }
       }
       conn.close(); // Closes the connection
   }

   // Validates the user input
   public int validateInput(int upperBound, String inputType)
   {
       Scanner in = new Scanner(System.in);
       boolean valid = false;
       int choice = 0;

       while (!valid) // While the user input is invalid
       {
           try
           {
               choice = Integer.parseInt(in.nextLine()); // Gets user input

               while (choice < 1 || choice > upperBound) // While the input falls outside the valid boundary
               {
                   System.out.println("Invalid input! Enter " + inputType + " again: "); // Displays relevant error message
                   choice = Integer.parseInt(in.nextLine()); // Gets user input
               }
               valid = true;
           }
           catch (Exception e) // Displays relevant error message if user enters an invalid data type
           {
               System.out.println("Invalid input! Enter " + inputType + " again: ");
           }
       }
       return choice;
   }

   public String validateDate()
   {
       Scanner in = new Scanner(System.in);
       boolean valid = false;
       String date = "";

       while (!valid) // While the date is invalid
       {
           try
           {
               date = in.nextLine(); // Gets date
               LocalDate.parse(date, DateTimeFormatter.ofPattern("uuuu-MM-dd")); // Parses the date
               valid = true; // If there is no error, the date is valid
           }
           catch (Exception e) // If the date is in the incorrect format, display error message
           {
               System.out.println("Invalid input! Enter date again (YYYY-MM-DD): ");
           }
       }
       return date;
   }

   // Displays the main menu
   public void displayMainMenu()
   {
       System.out.println("Gatwick Airport Navigator Main Menu:");
       System.out.println("------------------------------------");
       System.out.println("1) View facilities");
       System.out.println("2) Find shortest route");
       System.out.println("3) Navigation history");
       System.out.println("Enter option number: ");
   }

   // Displays the "View facilities" submenu
   public void displayViewFacilitiesMenu()
   {
       System.out.println("\n1) View all facilities");
       System.out.println("2) View specific facility");
       System.out.println("3) View open facilities");
       System.out.println("Enter option number: ");
   }

   // Displays the "Navigation history" submenu
   public void displayNavigationHistoryMenu()
   {
       System.out.println("\n1) View navigation history");
       System.out.println("2) Delete navigation history");
       System.out.println("Enter option number: ");
   }

   // Displays the ID and name of all facilities
   public void displayAllFacilities()
   {
       Facility[] facilities = databaseConnect.getFacilities(); // Gets a list of all the facilities from the database

       // Displays the ID and name for each facility
       System.out.println("\nFacility ID : Facility name");
       for (Facility facility : facilities)
       {
           System.out.println(facility.getFacilityID() + " : " + facility.getFacilityName());
       }
   }

   // Displays the details for all facilities
   public void displayFacilityReport()
   {
       Facility[] facilities = databaseConnect.getFacilities(); // Gets a list of all the facilities from the database

       // Displays the information for each facility
       for (Facility facility : facilities)
       {
           System.out.println("\nFacility ID: " + facility.getFacilityID());
           System.out.println("Facility name: " + facility.getFacilityName());
           System.out.println("Facility description: " + facility.getFacilityDescription());
           System.out.println("Opening time: " + facility.getOpeningTime());
           System.out.println("Closing time: " + facility.getClosingTime());
       }
   }

   // Displays the details for all categories
   public void displayAllCategories()
   {
       Category[] categories = databaseConnect.getCategories(); // Gets a list of categories from the database

       // Displays information about each category
       System.out.println("Category ID : Category name");
       for (Category category : categories)
       {
           System.out.println("\n" + category.getCategoryID() + " : " + category.getCategoryName());
           System.out.println("Description: " + category.getCategoryDescription());
       }
       System.out.println("Enter a category ID: ");
   }

   // Displays the details for all facilities of a given category
   public void displayFacilityReport(int categoryID)
   {
       Facility[] facilities = databaseConnect.getFacilities(categoryID); // Gets a list of all the facilities of the given category from the database

       // Displays the information for each facility
       for (Facility facility : facilities)
       {
           System.out.println("\nFacility ID: " + facility.getFacilityID());
           System.out.println("Facility name: " + facility.getFacilityName());
           System.out.println("Facility description: " + facility.getFacilityDescription());
           System.out.println("Opening time: " + facility.getOpeningTime());
           System.out.println("Closing time: " + facility.getClosingTime());
       }
   }

   // Displays the details for a specific facility
   public void displaySpecificFacility(int facilityID)
   {
       Facility facility = databaseConnect.getFacility(facilityID); // Gets the facility with the matching ID from the database

       // Displays the information for the facility
       System.out.println("\nFacility ID: " + facility.getFacilityID());
       System.out.println("Facility name: " + facility.getFacilityName());
       System.out.println("Facility description: " + facility.getFacilityDescription());
       System.out.println("Opening time: " + facility.getOpeningTime());
       System.out.println("Closing time: " + facility.getClosingTime());
   }

   // Displays the details for all open facilities
   public void displayOpenFacilityReport()
   {
       Facility[] facilities = databaseConnect.getOpenFacilities(); // Gets a list of open facilities from the database

       // Displays the information for each facility
       for (Facility facility : facilities)
       {
           System.out.println("\nFacility ID: " + facility.getFacilityID());
           System.out.println("Facility name: " + facility.getFacilityName());
           System.out.println("Facility description: " + facility.getFacilityDescription());
           System.out.println("Opening time: " + facility.getOpeningTime());
           System.out.println("Closing time: " + facility.getClosingTime());
       }
   }

   // Displays the details for all open facilities of a given category
   public void displayOpenFacilityReport(int categoryID)
   {
       Facility[] facilities = databaseConnect.getOpenFacilities(categoryID); // Gets a list of open facilities of the specific category from the database

       // Displays the information for each facility
       for (Facility facility : facilities)
       {
           System.out.println("\nFacility ID: " + facility.getFacilityID());
           System.out.println("Facility name: " + facility.getFacilityName());
           System.out.println("Facility description: " + facility.getFacilityDescription());
           System.out.println("Opening time: " + facility.getOpeningTime());
           System.out.println("Closing time: " + facility.getClosingTime());
       }
   }

   // Finds the shortest route between two facilities
   public void findShortestRoute(int startingFacilityID, int destinationFacilityID)
   {
       Graph graph = getGraph(); // Gets a graph containing all facilities

       int[] path = graph.path(startingFacilityID, destinationFacilityID); // Gets a list of the facility IDs of the facilities that form the path from the starting facility to the destination facility
       String pathNames = "";
       String facilityName;

       System.out.println("\nShortest route:\n");

       // Displays each facility name and adds it to pathNames, which will be stored in NavigationHistory
       for (int facilityID : path)
       {
           if (facilityID != 0)
           {
               facilityName = databaseConnect.getFacilityName(facilityID);
               System.out.println(facilityName);
               pathNames += facilityName + "\t";
           }
       }
       double pathLength = Math.round(graph.pathLength(startingFacilityID, destinationFacilityID) * 10.0) / 10.0; // Calculates the journey time to one decimal place

       databaseConnect.addRouteToNavigationHistory(new NavigationHistory(databaseConnect.generateRouteID(), startingFacilityID, destinationFacilityID, pathNames, pathLength, LocalDate.now())); // Adds the route to the navigation history
       System.out.println("\nJourney time (minutes): " + pathLength); // Displays the journey time
   }

   // Returns a graph containing all facilities
   private Graph getGraph()
   {
       FacilityConnection[] facilityConnections = databaseConnect.getFacilityConnections(); // Gets a list of facility connections from the database
       Graph graph = new Graph(databaseConnect.getNumberOfFacilities()); // Initialises a graph with maximum size equal to the number of facilities

       for (FacilityConnection facilityConnection : facilityConnections) // Adds each edge to the graph
       {
           graph.add(facilityConnection.getStartingFacilityID(), facilityConnection.getDestinationFacilityID(), facilityConnection.getTravelTime());
       }
       return graph;
   }

   // Displays the full navigation history
   public void displayNavigationHistory()
   {
       NavigationHistory[] navigationHistory = databaseConnect.getNavigationHistory(); // Gets a list of routes from the navigation history from the database

       // Displays the information for each route
       for (NavigationHistory route : navigationHistory)
       {
           System.out.println("\nRoute ID: " + route.getRouteID());
           System.out.println("Starting facility ID: " + route.getStartingFacilityID());
           System.out.println("Destination facility ID: " + route.getDestinationFacilityID());
           System.out.println("Route: " + route.getRoute());
           System.out.println("Route time: " + route.getRouteTime());
           System.out.println("Date: " + route.getDate());
       }
   }

   // Displays the navigation history that occurred on a specific date
   public void displayNavigationHistory(String date)
   {
       NavigationHistory[] navigationHistory = databaseConnect.getNavigationHistory(date); // Gets a list of routes that occurred on the specific date from the database

       if (navigationHistory.length == 0) // If the list is empty, no routes were calculated on that day, or the history was deleted
       {
           System.out.println("No routes are available for this day!");
       }
       else // If routes were calculated on the date, display the information for each route
       {
           for (NavigationHistory route : navigationHistory)
           {
               System.out.println("\nRoute ID: " + route.getRouteID());
               System.out.println("Starting facility ID: " + route.getStartingFacilityID());
               System.out.println("Destination facility ID: " + route.getDestinationFacilityID());
               System.out.println("Route: " + route.getRoute());
               System.out.println("Route time: " + route.getRouteTime());
               System.out.println("Date: " + route.getDate());
           }
       }
   }

   // Deletes the full navigation history
   public void deleteNavigationHistory()
   {
       if (databaseConnect.getNavigationHistory().length == 0) // If the navigation history is empty, displays the appropriate message
       {
           System.out.println("The history is empty!");
       }
       else // If the history is not empty, deletes all routes from the history
       {
           databaseConnect.deleteNavigationHistory();
           System.out.println("All history deleted!");
       }
   }

   // Deletes the navigation history of a specific date
   public void deleteNavigationHistory(String date)
   {
       if (databaseConnect.getNavigationHistory(date).length == 0) // If no routes are available for the provided date, display the appropriate error message
       {
           System.out.println("No history available for this date!");
       }
       else // If routes are available for the given date, delete these routes
       {
           databaseConnect.deleteNavigationHistory(date);
           System.out.println("All history for this date deleted!");
       }
   }
}
