package src;

// FacilityConnection class
public class FacilityConnection
{
   // Attributes
   private final int startingFacilityID;
   private final int destinationFacilityID;
   private final double travelTime;

   // Constructor
   public FacilityConnection(int startingFacilityID, int destinationFacilityID, double travelTime)
   {
       this.startingFacilityID = startingFacilityID;
       this.destinationFacilityID = destinationFacilityID;
       this.travelTime = travelTime;
   }

   // Getter methods for the attributes

   public int getStartingFacilityID()
   {
       return startingFacilityID;
   }

   public int getDestinationFacilityID()
   {
       return destinationFacilityID;
   }

   public double getTravelTime()
   {
       return travelTime;
   }
}
