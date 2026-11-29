package src;

// Category class
public class Category
{
   // Attributes
   private final int categoryID;
   private final String categoryName;
   private final String categoryDescription;

   // Constructor
   public Category(int categoryID, String categoryName, String categoryDescription)
   {
       this.categoryID = categoryID;
       this.categoryName = categoryName;
       this.categoryDescription = categoryDescription;
   }

   // Getter methods for the attributes

   public int getCategoryID()
   {
       return categoryID;
   }

   public String getCategoryName()
   {
       return categoryName;
   }

   public String getCategoryDescription()
   {
       return categoryDescription;
   }
}
