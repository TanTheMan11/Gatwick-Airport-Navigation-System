package src;

// Facility class
public class Facility
{
   // Attributes
   private final int facilityID;
   private final String facilityName;
   private final String facilityDescription;
   private final String openingTime;
   private final String closingTime;

   // Constructor
   public Facility(int facilityID, String facilityName, String facilityDescription, String openingTime, String closingTime)
   {
       this.facilityID = facilityID;
       this.facilityName = facilityName;
       this.facilityDescription = facilityDescription;
       this.openingTime = openingTime;
       this.closingTime = closingTime;
   }

   // Getter methods for the attributes

   public int getFacilityID()
   {
       return facilityID;
   }

   public String getFacilityName()
   {
       return facilityName;
   }

   public String getFacilityDescription()
   {
       return facilityDescription;
   }

   public String getOpeningTime()
   {
       return openingTime;
   }

   public String getClosingTime()
   {
       return closingTime;
   }
}
