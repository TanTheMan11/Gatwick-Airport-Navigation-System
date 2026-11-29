package src;

// Imports libraries
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.sql.SQLException;
import java.sql.ResultSet;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;

// Database operations class
public class DatabaseConnect
{
   private Connection conn = null; // Creates a connection with the database

   // Constructor connects with the database
   public DatabaseConnect()
   {
   try
       {
           Class.forName("org.sqlite.JDBC");//Specifies the SQLite Java driver
           conn = DriverManager.getConnection("jdbc:sqlite:Gatwick Airport Navigator Database.db");//Specifies the database, since relative in the main project folder
           conn.setAutoCommit(false);// Important as you want control of when data is written
       } catch (Exception e)
       {
           System.err.println(e.getClass().getName() + ": " + e.getMessage());
           System.exit(0);
       }
   }

   // Closes the connection with the database
   public void close()
   {
       try
       {
           conn.close();
       }
       catch (SQLException ex)
       {
           Logger.getLogger(DatabaseConnect.class.getName()).log(Level.SEVERE, null, ex);
       }
   }

   // Returns a list containing every facility
   public Facility[] getFacilities()
   {
       ArrayList<Facility> facilities = new ArrayList<>();

       try
       {
           Statement stmt = conn.createStatement();
           ResultSet rs = stmt.executeQuery("SELECT * FROM Facility"); // Selects all facilities

           while (rs.next()) // Adds every facility from the result set to the list
           {
               facilities.add(new Facility(rs.getInt("FacilityID"), rs.getString("FacilityName"), rs.getString("FacilityDescription"), rs.getString("OpeningTime"), rs.getString("ClosingTime")));
           }
           rs.close();
           stmt.close();
       }
       catch (SQLException e)
       {
           System.err.println(e.getClass().getName() + ": " + e.getMessage());
       }
       return facilities.toArray(new Facility[0]);
   }

   // Returns a list containing every category
   public Category[] getCategories()
   {
       ArrayList<Category> categories = new ArrayList<>();

       try
       {
           Statement stmt = conn.createStatement();
           ResultSet rs = stmt.executeQuery("SELECT * FROM Category"); // Selects all categories

           while (rs.next()) // Adds every facility from the result set to the list
           {
               categories.add(new Category(rs.getInt("CategoryID"), rs.getString("CategoryName"), rs.getString("CategoryDescription")));
           }
           rs.close();
           stmt.close();
       }
       catch (SQLException e)
       {
           System.err.println(e.getClass().getName() + ": " + e.getMessage());
       }
       return categories.toArray(new Category[0]);
   }

   // Returns a list containing every facility of a specific category
   public Facility[] getFacilities(int categoryID)
   {
       ArrayList<Facility> facilities = new ArrayList<>();

       try
       {
           Statement stmt = conn.createStatement();
           ResultSet rs = stmt.executeQuery("SELECT Facility.FacilityID, FacilityName, FacilityDescription, OpeningTime, ClosingTime FROM Facility, FacilityCategory WHERE CategoryID = " + categoryID + " AND Facility.FacilityID = FacilityCategory.FacilityID "); // Selects all facilities that are part of the category

           while (rs.next()) // Adds every facility from the result set to the list
           {
               facilities.add(new Facility(rs.getInt("FacilityID"), rs.getString("FacilityName"), rs.getString("FacilityDescription"), rs.getString("OpeningTime"), rs.getString("ClosingTime")));
           }
           rs.close();
           stmt.close();
       }
       catch (SQLException e)
       {
           System.err.println(e.getClass().getName() + ": " + e.getMessage());
       }
       return facilities.toArray(new Facility[0]);
   }

   // Returns a facility provided its ID
   public Facility getFacility(int facilityID)
   {
       Facility facility = null;

       try
       {
           Statement stmt = conn.createStatement();
           ResultSet rs = stmt.executeQuery("SELECT * FROM Facility WHERE FacilityID = " + facilityID); // Selects the facility with the matching ID

           facility = new Facility(rs.getInt("FacilityID"), rs.getString("FacilityName"), rs.getString("FacilityDescription"), rs.getString("OpeningTime"), rs.getString("ClosingTime"));

           rs.close();
           stmt.close();
       }
       catch (SQLException e)
       {
           System.err.println(e.getClass().getName() + ": " + e.getMessage());
       }
       return facility;
   }

   // Returns a list containing every open facility
   public Facility[] getOpenFacilities()
   {
       ArrayList<Facility> facilities = new ArrayList<>();

       try
       {
           Statement stmt = conn.createStatement();
           ResultSet rs = stmt.executeQuery("SELECT * FROM Facility"); // Selects all facilities

           LocalTime openingTime;
           LocalTime closingTime;
           LocalTime currentTime = LocalTime.now();

           while (rs.next()) // Checks the timings of each facility and adds the facility to the list if it is open
           {
               // Parses the opening and closing times of the facility
               openingTime = LocalTime.parse(rs.getString("OpeningTime"), DateTimeFormatter.ofPattern("HH:mm:ss"));
               closingTime = LocalTime.parse(rs.getString("ClosingTime"), DateTimeFormatter.ofPattern("HH:mm:ss"));

               if (currentTime.isAfter(openingTime) && currentTime.isBefore(closingTime)) // If the current time falls between the opening and closing time of the facility, the facility is open so is added to the list
               {
                   facilities.add(new Facility(rs.getInt("FacilityID"), rs.getString("FacilityName"), rs.getString("FacilityDescription"), rs.getString("OpeningTime"), rs.getString("ClosingTime")));
               }
           }
           rs.close();
           stmt.close();
       }
       catch (SQLException e)
       {
           System.err.println(e.getClass().getName() + ": " + e.getMessage());
       }
       return facilities.toArray(new Facility[0]);
   }

   // Returns a list containing every open facility of a specific category
   public Facility[] getOpenFacilities(int categoryID)
   {
       ArrayList<Facility> facilities = new ArrayList<>();

       try
       {
           Statement stmt = conn.createStatement();
           ResultSet rs = stmt.executeQuery("SELECT Facility.FacilityID, FacilityName, FacilityDescription, OpeningTime, ClosingTime FROM Facility, FacilityCategory WHERE CategoryID = " + categoryID + " AND Facility.FacilityID = FacilityCategory.FacilityID "); // Selects all facilities that are part of the category

           LocalTime openingTime;
           LocalTime closingTime;
           LocalTime currentTime = LocalTime.now();

           while (rs.next()) // Checks the timings of each facility and adds the facility to the list if it is open
           {
               // Parses the opening and closing times of the facility
               openingTime = LocalTime.parse(rs.getString("OpeningTime"), DateTimeFormatter.ofPattern("HH:mm:ss"));
               closingTime = LocalTime.parse(rs.getString("ClosingTime"), DateTimeFormatter.ofPattern("HH:mm:ss"));

               if (currentTime.isAfter(openingTime) && currentTime.isBefore(closingTime)) // If the current time falls between the opening and closing time of the facility, the facility is open so is added to the list
               {
                   facilities.add(new Facility(rs.getInt("FacilityID"), rs.getString("FacilityName"), rs.getString("FacilityDescription"), rs.getString("OpeningTime"), rs.getString("ClosingTime")));
               }
           }
           rs.close();
           stmt.close();
       }
       catch (SQLException e)
       {
           System.err.println(e.getClass().getName() + ": " + e.getMessage());
       }
       return facilities.toArray(new Facility[0]);
   }

   // Returns a list containing every facility connection
   public FacilityConnection[] getFacilityConnections()
   {
       ArrayList<FacilityConnection> facilityConnections = new ArrayList<>();

       try
       {
           Statement stmt = conn.createStatement();
           ResultSet rs = stmt.executeQuery("SELECT * FROM FacilityConnection"); // Selects all facility connections

           while (rs.next()) // Adds every connection from the result set to the list
           {
               facilityConnections.add(new FacilityConnection(rs.getInt("StartingFacilityID"), rs.getInt("DestinationFacilityID"), rs.getFloat("TravelTime")));
           }
           rs.close();
           stmt.close();
       }
       catch (SQLException e)
       {
           System.err.println(e.getClass().getName() + ": " + e.getMessage());
       }
       return facilityConnections.toArray(new FacilityConnection[0]);
   }

   // Returns the number of facilities
   public int getNumberOfFacilities()
   {
       int facilities = 0;

       try
       {
           Statement stmt = conn.createStatement();
           ResultSet rs = stmt.executeQuery("SELECT COUNT(*) FROM Facility"); // Counts the facilities

           facilities = rs.getInt("COUNT(*)");

           rs.close();
           stmt.close();
       }
       catch (SQLException e)
       {
           System.err.println(e.getClass().getName() + ": " + e.getMessage());
       }
       return facilities;
   }

   // Returns the number of categories
   public int getNumberOfCategories()
   {
       int categories = 0;

       try
       {
           Statement stmt = conn.createStatement();
           ResultSet rs = stmt.executeQuery("SELECT COUNT(*) FROM Category"); // Counts the categories

           categories = rs.getInt("COUNT(*)");

           rs.close();
           stmt.close();
       }
       catch (SQLException e)
       {
           System.err.println(e.getClass().getName() + ": " + e.getMessage());
       }
       return categories;
   }

   // Returns the facility name provided its ID
   public String getFacilityName(int facilityID)
   {
       String facility = "";
       try
       {
           Statement stmt = conn.createStatement();

           // Selects the customer name of the given ID
           ResultSet rs = stmt.executeQuery("SELECT FacilityName FROM Facility WHERE FacilityID = " + facilityID); // Selects the name of the facility with the matching ID

           facility = rs.getString("FacilityName");

           rs.close();
           stmt.close();
       }
       catch (SQLException e)
       {
           System.err.println(e.getClass().getName() + ": " + e.getMessage());
       }
       return facility;
   }

   // Generates an ID for a new record
   public int generateRouteID()
   {
       int lastRouteID = 0; // Default ID for an empty table

       try
       {
           Statement stmt = conn.createStatement();

           // Selects the greatest ID in NavigationHistory
           ResultSet rs = stmt.executeQuery("SELECT MAX(RouteID) FROM NavigationHistory");

           lastRouteID = rs.getInt("MAX(RouteID)");

           rs.close();
           stmt.close();
       }
       catch (SQLException e)
       {
           System.err.println(e.getClass().getName() + ": " + e.getMessage());
       }
       return lastRouteID + 1; // Increments the greatest ID to generate new ID
   }

   // Adds a route to the navigation history
   public void addRouteToNavigationHistory(NavigationHistory route)
   {
       try
       {
           Statement stmt = conn.createStatement();

           // Inserts the route into the NavigationHistory relation
           stmt.executeUpdate("INSERT INTO NavigationHistory (RouteID, StartingFacilityID, DestinationFacilityID, Route, RouteTime, Date) " + "VALUES (" + route.getRouteID() + ", " + route.getStartingFacilityID() + ", " +  route.getDestinationFacilityID() + ", '" + route.getRoute() + "', '" + route.getRouteTime() + "', '" + route.getDate() + "');");

           stmt.close();
           conn.commit();
       }
       catch (SQLException e)
       {
           System.err.println(e.getClass().getName() + ": " + e.getMessage());
       }
   }

   // Returns a list containing every route from the navigation history
   public NavigationHistory[] getNavigationHistory()
   {
       ArrayList<NavigationHistory> navigationHistory = new ArrayList<>();

       try
       {
           Statement stmt = conn.createStatement();
           ResultSet rs = stmt.executeQuery("SELECT * FROM NavigationHistory"); // Selects all routes

           while (rs.next()) // Adds each route from the result set to the list
           {
               navigationHistory.add(new NavigationHistory(rs.getInt("RouteID"), rs.getInt("StartingFacilityID"), rs.getInt("DestinationFacilityID"), rs.getString("Route"), rs.getFloat("RouteTime"), LocalDate.parse(rs.getString("Date"))));
           }
           rs.close();
           stmt.close();
       }
       catch (SQLException e)
       {
           System.err.println(e.getClass().getName() + ": " + e.getMessage());
       }
       return navigationHistory.toArray(new NavigationHistory[0]);
   }

   // Returns a list containing every route from the navigation history that occurred on a specific date
   public NavigationHistory[] getNavigationHistory(String date)
   {
       ArrayList<NavigationHistory> navigationHistory = new ArrayList<>();

       try
       {
           Statement stmt = conn.createStatement();
           ResultSet rs = stmt.executeQuery("SELECT * FROM NavigationHistory WHERE Date = '" + date + "'"); // Selects all routes with the matching date

           while (rs.next()) // Adds every route from the result set to the list
           {
               navigationHistory.add(new NavigationHistory(rs.getInt("RouteID"), rs.getInt("StartingFacilityID"), rs.getInt("DestinationFacilityID"), rs.getString("Route"), rs.getFloat("RouteTime"), LocalDate.parse(rs.getString("Date"))));
           }
           rs.close();
           stmt.close();
       }
       catch (SQLException e)
       {
           System.err.println(e.getClass().getName() + ": " + e.getMessage());
       }
       return navigationHistory.toArray(new NavigationHistory[0]);
   }

   // Deletes the entire navigation history
   public void deleteNavigationHistory()
   {
       try
       {
           Statement stmt = conn.createStatement();

           stmt.executeUpdate("DELETE FROM NavigationHistory"); // Deletes every route

           stmt.close();
           conn.commit();
       }
       catch (SQLException e)
       {
           System.err.println(e.getClass().getName() + ": " + e.getMessage());
       }
   }

   // Deletes the routes from the navigation history that occurred on a specific date
   public void deleteNavigationHistory(String date)
   {
       try
       {
           Statement stmt = conn.createStatement();

           stmt.executeUpdate("DELETE FROM NavigationHistory WHERE Date = '" + date + "'"); // Deletes the routes with the matching date

           stmt.close();
           conn.commit();
       }
       catch (SQLException e)
       {
           System.err.println(e.getClass().getName() + ": " + e.getMessage());
       }
   }
}
