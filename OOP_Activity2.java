/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package oop_activity2;


public class OOP_Activity2 {

    
    public static void main(String[] args) {
      EngineeringPoint pointA =  new EngineeringPoint(3, 4);
      EngineeringPoint pointB =  new EngineeringPoint (9, 12);
        
      double distance = pointA.calculateDistance(pointB);
      String slope = pointA.calculateSlope(pointB);
      
        System.out.println("==== ENGINEERING DISTANCE AND SLOPE ANALYZER ====");
        System.out.println("Point A: ("+pointA.getX()+ ", " +pointA.getY()+ ")" );
        System.out.println("Point A: ("+pointB.getX()+ ", " +pointB.getY()+ ")" );
   
        System.out.println("Distance: "+distance+" units" );      
        System.out.println("Slope:" +slope );
    }
    
    
}
