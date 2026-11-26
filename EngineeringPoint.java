
package oop_activity2;

public class EngineeringPoint {
    double x;
    double y;
    
    public EngineeringPoint(double x, double y){
    this.x = x;
    this.y = y;
    }

    void setX(double x){
    this.x = x;
    }
    void setY(double y){
    this.y= y;
    }

    double getX(){
    return this.x;
    }
    double getY(){
    return this.y;
    }
    
    public double calculateDistance(EngineeringPoint point){
    double changeinX= point.getX() - this.x; 
    double changeinY= point.getY() - this.y;
    return Math.sqrt(Math.pow(changeinX, 2)+ Math.pow(changeinY, 2));
    }
    
    public String calculateSlope(EngineeringPoint point){
    double changeinX = point.getX() - this.x;
    if (changeinX ==0){
    return "Undefined Slope";
    }
    double changeinY = point.getY() - this.y;
    
    double slope=changeinY/ changeinX;
    if(slope==0){
      slope = 0.0;
    }
    return Double.toString(slope);
    }
    
}
    


