package src;

import java.time.LocalDate;

// NavigationHistory class
public class NavigationHistory
{
   // Attributes
   private final int routeID;
   private final int startingFacilityID;
   private final int destinationFacilityID;
   private final String route;
   private final double routeTime;
   private final LocalDate date;

   // Constructor
   public NavigationHistory(int routeID, int startingFacilityID, int destinationFacilityID, String route, double routeTime, LocalDate date)
   {
       this.routeID = routeID;
       this.startingFacilityID = startingFacilityID;
       this.destinationFacilityID = destinationFacilityID;
       this.route = route;
       this.routeTime = routeTime;
       this.date = date;
   }

   // Getter methods for the attributes

   public int getRouteID()
   {
       return routeID;
   }

   public int getStartingFacilityID()
   {
       return startingFacilityID;
   }

   public int getDestinationFacilityID()
   {
       return destinationFacilityID;
   }

   public String getRoute()
   {
       return route;
   }

   public double getRouteTime()
   {
       return routeTime;
   }

   public LocalDate getDate()
   {
       return date;
   }
}
