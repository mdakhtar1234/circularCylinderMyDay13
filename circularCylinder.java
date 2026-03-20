import java.util.Scanner;

public class circularCylinder {
    public static void main(String[] args) {
        

        // Right circularCylinder 
  
  Scanner sc =new Scanner (System.in);
        System.out.print("Enter the Radius  = ");
        float radius = sc.nextFloat();
        
        System.out.print("Enter the Height = ");
        float height = sc.nextFloat();
      
        // volume
        float volume = 3.14159f * radius  * radius* height;
        System.out.println( " Volume  = " +volume);
        
        // curved surface Area (CSA)
       float curvedSurfaceArea = 2 * 3.14159f * radius  * height ;
        System.out.println("curved surface Area =  " +curvedSurfaceArea );
       
        // Total Surface Area 
         float totalSurfaceArea = 2 * 3.14159f * radius * ( height  * radius ) ;
            System.out.println("Total Surface Area =  " +totalSurfaceArea );
        
            
            // Area of the Base 
            float areaOfBase = 3.14159f * radius  * radius;
            System.out.print("Area of the Base = " +areaOfBase );
  
  
    }
}
